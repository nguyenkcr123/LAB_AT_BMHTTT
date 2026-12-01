package week_04;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

final class HistoryDao {
    private HistoryDao() {}

    static String record(String actor, String action, boolean success) {
        DbConfig config = DbConfig.active();
        if (config == null) {
            return "";
        }
        try (Connection connection = config.open();
                var query = connection.prepareStatement("""
                    INSERT INTO dbo.EventHistory(actor, action_name, result_status)
                    VALUES (?, ?, ?)
                    """)) {
            query.setString(1, actor);
            query.setString(2, action);
            query.setString(3, success ? "SUCCESS" : "FAIL");
            query.executeUpdate();
            return "";
        } catch (SQLException ex) {
            return " Không ghi được lịch sử SQL.";
        }
    }

    static List<Event> recent(DbConfig config) throws SQLException {
        if (config == null) {
            throw new IllegalStateException("Hãy Test Connection tại cửa sổ Kết nối SQL Server.");
        }
        try (Connection connection = config.open();
                var query = connection.prepareStatement("""
                    SELECT TOP (200) id, event_time, actor, action_name, result_status
                    FROM dbo.EventHistory ORDER BY id DESC
                    """);
                var rows = query.executeQuery()) {
            List<Event> history = new ArrayList<>();
            while (rows.next()) {
                history.add(new Event(rows.getLong(1), rows.getTimestamp(2).toLocalDateTime(),
                        rows.getString(3), rows.getString(4), rows.getString(5)));
            }
            return history;
        }
    }

    record Event(long id, LocalDateTime time, String actor, String action, String result) {}
}
