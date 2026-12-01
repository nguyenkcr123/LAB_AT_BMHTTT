package week_04;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import java.sql.Connection;
import java.sql.SQLException;

record DbConfig(String host, int port, String database, String user, String password, boolean trustCertificate) {
    private static volatile DbConfig active;

    Connection open() throws SQLException {
        if (host.isBlank() || database.isBlank() || user.isBlank() || password.isEmpty()) {
            throw new IllegalArgumentException("Điền máy chủ, cơ sở dữ liệu, tài khoản và mật khẩu.");
        }
        SQLServerDataSource source = new SQLServerDataSource();
        source.setServerName(host);
        source.setPortNumber(port);
        source.setDatabaseName(database);
        source.setUser(user);
        source.setPassword(password);
        source.setEncrypt("true");
        source.setTrustServerCertificate(trustCertificate);
        source.setLoginTimeout(5);
        source.setSocketTimeout(5000);
        return source.getConnection();
    }

    static DbConfig active() {
        return active;
    }

    void activate() {
        active = this;
    }
}
