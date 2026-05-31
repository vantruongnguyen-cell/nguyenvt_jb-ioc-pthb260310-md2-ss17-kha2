package model;

import java.sql.*;

public class TaskManagement {
    private final String url = "jdbc:postgresql://localhost:5432/JavaFundamental_Session17";
    private final String user = "postgres";
    private final String password = "nguyenrikkei";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public void addTask(String taskName, String status) {
        try (Connection conn = connect();
             CallableStatement stmt = conn.prepareCall("CALL add_task(?, ?)")) {
            stmt.setString(1, taskName);
            stmt.setString(2, status);
            stmt.execute();
            System.out.println("Đã thêm công việc!");
        } catch (SQLException e) { System.err.println("Lỗi: " + e.getMessage()); }
    }

    public void listTasks() {
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM list_tasks()")) {
            System.out.println("\n--- DANH SÁCH CÔNG VIỆC ---");
            while (rs.next()) {
                System.out.printf("[%d] %s - %s\n", rs.getInt("id"), rs.getString("task_name"), rs.getString("status"));
            }
        } catch (SQLException e) { System.err.println("Lỗi: " + e.getMessage()); }
    }

    public void updateTaskStatus(int taskId, String status) {
        try (Connection conn = connect();
             CallableStatement stmt = conn.prepareCall("CALL update_task_status(?, ?)")) {
            stmt.setInt(1, taskId);
            stmt.setString(2, status);
            stmt.execute();
            System.out.println("Đã cập nhật trạng thái!");
        } catch (SQLException e) { System.err.println("Lỗi: " + e.getMessage()); }
    }

    public void deleteTask(int taskId) {
        try (Connection conn = connect();
             CallableStatement stmt = conn.prepareCall("CALL delete_task(?)")) {
            stmt.setInt(1, taskId);
            stmt.execute();
            System.out.println("Đã xóa công việc!");
        } catch (SQLException e) { System.err.println("Lỗi: " + e.getMessage()); }
    }

    public void searchTaskByName(String name) {
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM search_task_by_name(?)")) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
            while (rs.next()) {
                System.out.printf("[%d] %s - %s\n", rs.getInt("id"), rs.getString("task_name"), rs.getString("status"));
            }
        } catch (SQLException e) { System.err.println("Lỗi: " + e.getMessage()); }
    }

    public void taskStatistics() {
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM task_statistics()")) {
            System.out.println("\n--- THỐNG KÊ CÔNG VIỆC ---");
            while (rs.next()) {
                System.out.printf("%s: %d\n", rs.getString("stat_status"), rs.getLong("total"));
            }
        } catch (SQLException e) { System.err.println("Lỗi: " + e.getMessage()); }
    }
}
