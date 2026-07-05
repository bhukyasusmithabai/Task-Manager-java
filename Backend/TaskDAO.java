import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TaskDAO {

    public void insertTask(String title) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO tasks(title, status) VALUES(?, 'Pending')";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, title);

            ps.executeUpdate();

            System.out.println("Task Inserted ✔");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showTasks() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM tasks";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- TASK LIST ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("status")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteTask(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM tasks WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Task Deleted ✔");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateTaskStatus(int id, String status) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE tasks SET status = ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Task Updated ✔");
            } else {
                System.out.println("Task Not Found ❌");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}