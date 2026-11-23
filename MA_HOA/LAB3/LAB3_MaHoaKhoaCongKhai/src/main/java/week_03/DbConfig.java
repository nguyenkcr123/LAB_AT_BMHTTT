package week_03;

import com.microsoft.sqlserver.jdbc.SQLServerDataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;

final class DbConfig {
    static final String DATABASE = "LAB3_MaHoaKhoaCongKhai";
    private static DbConfig active;

    private final String server;
    private final int port;
    private final String database;
    private final String user;
    private final char[] password;
    private final boolean windows;
    private final boolean trustLocalCertificate;

    DbConfig(String server, int port, String database, String user, char[] password,
            boolean windows, boolean trustLocalCertificate) {
        if (server.isBlank() || database.isBlank() || port < 1 || port > 65535) {
            throw new IllegalArgumentException("Nhập máy chủ, cơ sở dữ liệu và cổng từ 1 đến 65535.");
        }
        if (!windows && (user.isBlank() || password.length == 0)) {
            throw new IllegalArgumentException("Nhập tên đăng nhập và mật khẩu SQL Server.");
        }
        if (trustLocalCertificate && !server.equals("127.0.0.1") && !server.equals("localhost")
                && !server.equals("::1")) {
            throw new IllegalArgumentException("Chỉ tin chứng chỉ tự ký khi kết nối máy chủ cục bộ.");
        }
        this.server = server;
        this.port = port;
        this.database = database;
        this.user = user;
        this.password = windows ? new char[0] : password.clone();
        this.windows = windows;
        this.trustLocalCertificate = trustLocalCertificate;
    }

    Connection open() throws SQLException {
        SQLServerDataSource dataSource = new SQLServerDataSource();
        dataSource.setServerName(server);
        dataSource.setPortNumber(port);
        dataSource.setDatabaseName(database);
        dataSource.setEncrypt("true");
        dataSource.setTrustServerCertificate(trustLocalCertificate);
        dataSource.setLoginTimeout(5);
        dataSource.setSocketTimeout(5000);
        if (windows) {
            dataSource.setIntegratedSecurity(true);
        } else {
            dataSource.setUser(user);
            dataSource.setPassword(new String(password));
        }
        return dataSource.getConnection();
    }

    synchronized static void activate(DbConfig config) {
        if (active != null && active != config) {
            active.clear();
        }
        active = config;
    }

    synchronized static Connection openActive() throws SQLException {
        return active == null ? null : active.open();
    }

    void clear() {
        Arrays.fill(password, '\0');
    }
}
