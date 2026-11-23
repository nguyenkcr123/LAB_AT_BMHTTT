package week_03;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

final class HistoryDao {
    enum Operation { ENCRYPT, DECRYPT, SIGN, VERIFY }

    record Entry(long id, String algorithm, String operation, int inputLength,
                 boolean success, LocalDateTime createdAt) {
    }

    private HistoryDao() {
    }

    static void checkHistory(DbConfig config) throws SQLException {
        try (Connection connection = config.open();
             PreparedStatement query = connection.prepareStatement("SELECT TOP (0) Id FROM dbo.History");
             ResultSet rows = query.executeQuery()) {
            // Verify that JDBC can read the table in the selected database.
        }
    }

    static String log(String algorithm, Operation operation, int inputLength, boolean success) {
        String sql = "INSERT INTO dbo.History (Algorithm, Operation, InputLength, Success) VALUES (?, ?, ?, ?)";
        try (Connection connection = DbConfig.openActive()) {
            if (connection == null) {
                return "Chưa kết nối SQL Server";
            }
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, algorithm);
                statement.setString(2, operation.name());
                statement.setInt(3, inputLength);
                statement.setBoolean(4, success);
                statement.executeUpdate();
                return "Đã ghi lịch sử";
            }
        } catch (SQLException ex) {
            return "Lỗi ghi lịch sử SQL (" + ex.getErrorCode() + ")";
        }
    }

    static List<Entry> latest() throws SQLException {
        String sql = """
                SELECT TOP (100) Id, Algorithm, Operation, InputLength, Success, CreatedAt
                FROM dbo.History ORDER BY Id DESC
                """;
        try (Connection connection = DbConfig.openActive()) {
            if (connection == null) {
                throw new SQLException("Mở form Kết nối SQL Server và bấm Test Connection.");
            }
            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet rows = statement.executeQuery()) {
                List<Entry> history = new ArrayList<>();
                while (rows.next()) {
                    history.add(new Entry(rows.getLong("Id"), rows.getString("Algorithm"),
                            rows.getString("Operation"), rows.getInt("InputLength"), rows.getBoolean("Success"),
                            rows.getObject("CreatedAt", LocalDateTime.class)));
                }
                return history;
            }
        }
    }
}
