package week_05;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import java.sql.Connection;
import java.sql.SQLException;

final class DbConfig {
    private static volatile DbConfig active;

    final String host;
    final int port;
    final String database;
    final String user;
    final boolean trustCertificate;
    private final SQLServerDataSource source;

    DbConfig(String host, int port, String database, String user, char[] password, boolean trustCertificate) {
        if (host.isBlank() || database.isBlank() || user.isBlank() || password.length == 0) {
            throw new IllegalArgumentException("Điền máy chủ, cơ sở dữ liệu, tài khoản và mật khẩu SQL.");
        }
        if (port < 1 || port > 65535) {
            throw new IllegalArgumentException("Cổng SQL phải nằm trong khoảng 1–65535.");
        }
        this.host = host;
        this.port = port;
        this.database = database;
        this.user = user;
        this.trustCertificate = trustCertificate;
        source = new SQLServerDataSource();
        source.setServerName(host);
        source.setPortNumber(port);
        source.setDatabaseName(database);
        source.setUser(user);
        source.setPassword(new String(password));
        source.setEncrypt("true");
        source.setTrustServerCertificate(trustCertificate);
        source.setLoginTimeout(5);
        source.setSocketTimeout(10000);
    }

    Connection open() throws SQLException {
        return source.getConnection();
    }

    void test() throws SQLException {
        try (Connection con = open(); var stmt = con.createStatement();
                var permissions = stmt.executeQuery("""
                    SELECT
                      HAS_PERMS_BY_NAME('dbo.HashHistory', 'OBJECT', 'SELECT'),
                      HAS_PERMS_BY_NAME('dbo.HashHistory', 'OBJECT', 'INSERT'),
                      HAS_PERMS_BY_NAME('dbo.CertificateHistory', 'OBJECT', 'SELECT'),
                      HAS_PERMS_BY_NAME('dbo.CertificateHistory', 'OBJECT', 'INSERT'),
                      HAS_PERMS_BY_NAME('dbo.PasswordUsers', 'OBJECT', 'SELECT'),
                      HAS_PERMS_BY_NAME('dbo.PasswordUsers', 'OBJECT', 'INSERT'),
                      HAS_PERMS_BY_NAME('dbo.AuthHistory', 'OBJECT', 'SELECT'),
                      HAS_PERMS_BY_NAME('dbo.AuthHistory', 'OBJECT', 'INSERT')
                    """)) {
            permissions.next();
            for (int column = 1; column <= 8; column++) {
                if (!permissions.getBoolean(column)) {
                    throw new SQLException("Tài khoản SQL cần quyền SELECT và INSERT trên các bảng Lab 5.");
                }
            }
        }
    }

    static DbConfig active() {
        return active;
    }

    static DbConfig requireActive() {
        DbConfig config = active;
        if (config == null) {
            throw new IllegalStateException("Mở Kết nối SQL Server rồi bấm Kiểm tra kết nối trước.");
        }
        return config;
    }

    void activate() {
        active = this;
    }
}
