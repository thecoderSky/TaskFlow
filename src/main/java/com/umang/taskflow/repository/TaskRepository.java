package com.umang.taskflow.repository;

import com.umang.taskflow.enums.Priority;
import com.umang.taskflow.enums.RecurrenceType;
import com.umang.taskflow.enums.TaskStatus;
import com.umang.taskflow.model.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository extends BaseRepository {

    public boolean createTask(Task task) {

        String sql = """
                INSERT INTO tasks
                (title, description, priority, status,
                 recurrence_type, due_date,
                 estimated_minutes, actual_minutes,
                 category_id, user_id)
                VALUES (?,?,?,?,?,?,?,?,?,?)
                """;

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getPriority().name());
            ps.setString(4, task.getStatus().name());
            ps.setString(5, task.getRecurrenceType().name());
            ps.setTimestamp(6, Timestamp.valueOf(task.getDueDate()));
            ps.setInt(7, task.getEstimatedMinutes());
            ps.setInt(8, task.getActualMinutes());
            ps.setInt(9, task.getCategoryId());
            ps.setInt(10, task.getUserId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<Task> getAllTasks() {

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM tasks";

        try {

            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Task task = new Task();

                task.setId(rs.getInt("id"));
                task.setTitle(rs.getString("title"));
                task.setDescription(rs.getString("description"));
                task.setPriority(Priority.valueOf(rs.getString("priority")));
                task.setStatus(TaskStatus.valueOf(rs.getString("status")));
                task.setRecurrenceType(RecurrenceType.valueOf(rs.getString("recurrence_type")));

                Timestamp due = rs.getTimestamp("due_date");
                if (due != null)
                    task.setDueDate(due.toLocalDateTime());

                task.setEstimatedMinutes(rs.getInt("estimated_minutes"));
                task.setActualMinutes(rs.getInt("actual_minutes"));
                task.setCategoryId(rs.getInt("category_id"));
                task.setUserId(rs.getInt("user_id"));

                tasks.add(task);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tasks;

    }

    public boolean updateTaskStatus(int taskId, String status) {

        String sql = "UPDATE tasks SET status=? WHERE id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, taskId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteTask(int taskId) {

        String sql = "DELETE FROM tasks WHERE id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, taskId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public int getTotalTasks() {

        String sql = "SELECT COUNT(*) FROM tasks";

        try {

            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next())
                return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getCompletedTasks() {

        String sql = "SELECT COUNT(*) FROM tasks WHERE status='COMPLETED'";

        try {

            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next())
                return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getPendingTasks() {

        String sql = "SELECT COUNT(*) FROM tasks WHERE status='PENDING'";

        try {

            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next())
                return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public int getHighPriorityTasks() {

        String sql = "SELECT COUNT(*) FROM tasks WHERE priority='HIGH'";

        try {

            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next())
                return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
    public List<Task> searchByStatus(String status){

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM tasks WHERE status=?";

        try{

            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1,status);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Task task = new Task();

                task.setId(rs.getInt("id"));
                task.setTitle(rs.getString("title"));
                task.setDescription(rs.getString("description"));
                task.setPriority(Priority.valueOf(rs.getString("priority")));
                task.setStatus(TaskStatus.valueOf(rs.getString("status")));
                task.setRecurrenceType(RecurrenceType.valueOf(rs.getString("recurrence_type")));

                Timestamp due = rs.getTimestamp("due_date");

                if(due!=null)
                    task.setDueDate(due.toLocalDateTime());

                task.setEstimatedMinutes(rs.getInt("estimated_minutes"));
                task.setActualMinutes(rs.getInt("actual_minutes"));
                task.setCategoryId(rs.getInt("category_id"));
                task.setUserId(rs.getInt("user_id"));

                tasks.add(task);

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return tasks;

    }

}