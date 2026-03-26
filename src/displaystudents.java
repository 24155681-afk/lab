import java.sql.*;

public class displaystudents {
    public static void main(String[] args) {

        try {
            // Load Driver (for MySQL)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/your_database",
                    "root",
                    "Ansh@6307"
            );
            // Query
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            // Display records
            System.out.println("Student Records:");
            while (rs.next()) {
                int roll = rs.getInt("rollno");
                String name = rs.getString("name");
                String subject = rs.getString("subject");
                int marks = rs.getInt("marks");

                System.out.println(roll + " " + name + " " + subject + " " + marks);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}