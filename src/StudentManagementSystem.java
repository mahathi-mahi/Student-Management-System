import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    private static void addStudent(Scanner sc) {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, email) VALUES(?,?)")) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            ps.setString(1, name);
            ps.setString(2, email);
            int rows = ps.executeUpdate();
            System.out.println(rows + " student(s) added.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listStudents() {
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name, email FROM students ORDER BY id")) {
            System.out.println("ID	Name	Email");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t" + rs.getString("email"));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateStudent(Scanner sc) {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE students SET name=?, email=? WHERE id=?")) {
            System.out.print("Enter id: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Enter new name: ");
            String name = sc.nextLine();
            System.out.print("Enter new email: ");
            String email = sc.nextLine();
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " student(s) updated.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteStudent(Scanner sc) {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?")) {
            System.out.print("Enter id: ");
            int id = Integer.parseInt(sc.nextLine());
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " student(s) deleted.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n== Student Management System ==");
            System.out.println("1. Add student");
            System.out.println("2. List students");
            System.out.println("3. Update student");
            System.out.println("4. Delete student");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String ch = sc.nextLine();
            switch (ch) {
                case "1": addStudent(sc); break;
                case "2": listStudents(); break;
                case "3": updateStudent(sc); break;
                case "4": deleteStudent(sc); break;
                case "0": System.out.println("Bye!"); return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
