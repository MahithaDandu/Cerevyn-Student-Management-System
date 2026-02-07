import java.sql.*;
import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", "password");

            Scanner sc = new Scanner(System.in);
            System.out.println("1. Add Student");
            System.out.println("2. View Students");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student VALUES (?,?,?,?)");

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, dept);
                ps.setInt(4, marks);
                ps.executeUpdate();

                System.out.println("Student Added Successfully");

            } else if (choice == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM student");

                while (rs.next()) {
                    System.out.println(
                        rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getString(3) + " " +
                        rs.getInt(4));
                }
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
