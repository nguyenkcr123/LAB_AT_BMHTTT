package week_05;

import java.sql.Connection;
import java.sql.SQLException;

final class UserDao {
    private static final String DUMMY_HASH = "$2a$12$hMvA1zhfgkKEZAfA4QhnMuIfkxwJJTKktbYx6A/LJQ2buar/18qp2";

    private UserDao() {
    }

    static void register(DbConfig config, String username, String password) throws SQLException {
        String name = validateUsername(username);
        String hash = BCryptUtil.hash(password);
        String sql = "INSERT INTO dbo.PasswordUsers (Username, PasswordHash) VALUES (?, ?)";
        try (Connection con = config.open(); var stmt = con.prepareStatement(sql)) {
            con.setAutoCommit(false);
            stmt.setString(1, name);
            stmt.setString(2, hash);
            stmt.executeUpdate();
            HistoryDao.saveAuth(con, name, "REGISTER", true);
            con.commit();
        } catch (SQLException ex) {
            if (ex.getErrorCode() == 2627 || ex.getErrorCode() == 2601) {
                throw new IllegalArgumentException("Tên đăng nhập đã tồn tại.", ex);
            }
            throw ex;
        }
    }

    static boolean login(DbConfig config, String username, String password) throws SQLException {
        String name = validateUsername(username);
        BCryptUtil.validateLength(password);
        String storedHash = null;
        try (Connection con = config.open();
                var stmt = con.prepareStatement("SELECT PasswordHash FROM dbo.PasswordUsers WHERE Username = ?")) {
            stmt.setString(1, name);
            try (var result = stmt.executeQuery()) {
                if (result.next()) {
                    storedHash = result.getString(1);
                }
            }
            boolean matches = BCryptUtil.verify(password, storedHash == null ? DUMMY_HASH : storedHash);
            boolean success = matches && storedHash != null;
            HistoryDao.saveAuth(con, name, "LOGIN", success);
            return success;
        }
    }

    private static String validateUsername(String username) {
        String name = username.strip();
        if (name.isEmpty() || name.length() > 100) {
            throw new IllegalArgumentException("Tên đăng nhập phải có từ 1 đến 100 ký tự.");
        }
        return name;
    }
}
