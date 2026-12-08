package week_05;

import java.security.cert.X509Certificate;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

final class HistoryDao {
    private HistoryDao() {
    }

    record Digest(String algorithm, String inputType, String fileName, String hash) {
    }

    static String saveDigests(DbConfig config, Digest... digests) {
        if (config == null) {
            return "Chưa kết nối SQL Server.";
        }
        String sql = "INSERT INTO dbo.HashHistory (Algorithm, InputType, FileName, HashValue) VALUES (?, ?, ?, ?)";
        try (Connection con = config.open(); var stmt = con.prepareStatement(sql)) {
            con.setAutoCommit(false);
            for (Digest digest : digests) {
                stmt.setString(1, digest.algorithm());
                stmt.setString(2, digest.inputType());
                stmt.setString(3, digest.fileName());
                stmt.setString(4, digest.hash());
                stmt.addBatch();
            }
            stmt.executeBatch();
            con.commit();
            return "Đã lưu lịch sử SQL.";
        } catch (SQLException ex) {
            return "Lỗi lưu lịch sử SQL: " + ex.getMessage();
        }
    }

    static String saveCertificate(DbConfig config, X509Certificate certificate) throws Exception {
        if (config == null) {
            return "Chưa kết nối SQL Server.";
        }
        String sql = "INSERT INTO dbo.CertificateHistory (SubjectDN, SerialHex, Sha256Fingerprint) VALUES (?, ?, ?)";
        try (Connection con = config.open(); var stmt = con.prepareStatement(sql)) {
            stmt.setString(1, certificate.getSubjectX500Principal().getName());
            stmt.setString(2, SSLUtil.serialHex(certificate));
            stmt.setString(3, SSLUtil.fingerprint(certificate));
            stmt.executeUpdate();
            return "Đã lưu lịch sử SQL.";
        } catch (SQLException ex) {
            return "Lỗi lưu lịch sử SQL: " + ex.getMessage();
        }
    }

    static void saveAuth(Connection con, String username, String operation, boolean success) throws SQLException {
        String sql = "INSERT INTO dbo.AuthHistory (Username, Operation, Succeeded) VALUES (?, ?, ?)";
        try (var stmt = con.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, operation);
            stmt.setBoolean(3, success);
            stmt.executeUpdate();
        }
    }

    enum Category {
        DIGESTS("Hàm băm", new String[]{"ID", "Thuật toán", "Đầu vào", "Tên tệp", "HEX", "Thời gian"},
                "SELECT TOP (100) Id, Algorithm, InputType, FileName, RTRIM(HashValue), CreatedAt"
                        + " FROM dbo.HashHistory ORDER BY Id DESC"),
        CERTIFICATES("Chứng chỉ", new String[]{"ID", "Subject DN", "Serial", "Vân tay SHA-256", "Thời gian"},
                "SELECT TOP (100) Id, SubjectDN, SerialHex, Sha256Fingerprint, CreatedAt"
                        + " FROM dbo.CertificateHistory ORDER BY Id DESC"),
        AUTH("Đăng ký và đăng nhập", new String[]{"ID", "Tên đăng nhập", "Thao tác", "Kết quả", "Thời gian"},
                "SELECT TOP (100) Id, Username, Operation, CASE WHEN Succeeded = 1 THEN N'Thành công'"
                        + " ELSE N'Thất bại' END, CreatedAt FROM dbo.AuthHistory ORDER BY Id DESC");

        final String label;
        final String[] columns;
        final String sql;

        Category(String label, String[] columns, String sql) {
            this.label = label;
            this.columns = columns;
            this.sql = sql;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    static List<Object[]> load(DbConfig config, Category category) throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        try (Connection con = config.open(); var stmt = con.createStatement();
                var result = stmt.executeQuery(category.sql)) {
            while (result.next()) {
                Object[] row = new Object[category.columns.length];
                for (int column = 0; column < row.length; column++) {
                    row[column] = result.getObject(column + 1);
                }
                rows.add(row);
            }
        }
        return rows;
    }
}
