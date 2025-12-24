package com.student;

import java.sql.*;
import java.util.Scanner;
import java.time.LocalDateTime;

public class StudentRegister {

    // INSERT MULTIPLE STUDENTS
    static void insertStudent(Connection con, Scanner sc) throws Exception {

        char ch;
        do {
            System.out.println("\n✨ STUDENT REGISTRATION ✨");

            System.out.print("Enter Name       : ");
            String name = sc.next();

            System.out.print("Enter Roll No    : ");
            int roll = sc.nextInt();

            System.out.print("Enter Department : ");
            String dept = sc.next();

            LocalDateTime time = LocalDateTime.now();

            String sql = "INSERT INTO students2(name, roll, dept, reg_time) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, roll);
            ps.setString(3, dept);
            ps.setTimestamp(4, Timestamp.valueOf(time));

            ps.executeUpdate();
            System.out.println("✅ Student Registered Successfully at " + time);

            System.out.print("Add another student? (y/n): ");
            ch = sc.next().charAt(0);

        } while (ch == 'y' || ch == 'Y');
    }

    // VIEW ALL STUDENTS (TABLE FORMAT)
    static void viewStudents(Connection con) throws Exception {

        System.out.println("\n📋 STUDENT DETAILS");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("| %-3s | %-10s | %-6s | %-6s | %-20s |\n",
                "ID", "NAME", "ROLL", "DEPT", "REGISTERED TIME");
        System.out.println("--------------------------------------------------------------------------------");

        String sql = "SELECT * FROM students2";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.printf("| %-3d | %-10s | %-6d | %-6s | %-20s |\n",
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("roll"),
                    rs.getString("dept"),
                    rs.getTimestamp("reg_time"));
        }

        System.out.println("--------------------------------------------------------------------------------");

        if (!found) {
            System.out.println("❌ No student records found!");
        }
    }

    // SEARCH STUDENT BY ROLL
    static void searchStudent(Connection con, Scanner sc) throws Exception {

        System.out.println("\n🔍 SEARCH STUDENT");

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        String sql = "SELECT * FROM students2 WHERE roll=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, roll);

        ResultSet rs = ps.executeQuery();

        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("| %-3s | %-10s | %-6s | %-6s | %-20s |\n",
                "ID", "NAME", "ROLL", "DEPT", "REGISTERED TIME");
        System.out.println("--------------------------------------------------------------------------------");

        if (rs.next()) {
            System.out.printf("| %-3d | %-10s | %-6d | %-6s | %-20s |\n",
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("roll"),
                    rs.getString("dept"),
                    rs.getTimestamp("reg_time"));
        } else {
            System.out.println("❌ Student not found!");
        }

        System.out.println("--------------------------------------------------------------------------------");
    }

    // UPDATE STUDENT
    static void updateStudent(Connection con, Scanner sc) throws Exception {

        System.out.println("\n✏️ UPDATE STUDENT");

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        System.out.print("Enter New Department: ");
        String dept = sc.next();

        String sql = "UPDATE students2 SET dept=? WHERE roll=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, dept);
        ps.setInt(2, roll);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("✅ Student Updated Successfully!");
        else
            System.out.println("❌ Student not found!");
    }

    // DELETE STUDENT
    static void deleteStudent(Connection con, Scanner sc) throws Exception {

        System.out.println("\n🗑 DELETE STUDENT");

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        String sql = "DELETE FROM students2 WHERE roll=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, roll);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("🗑 Student Deleted Successfully!");
        else
            System.out.println("❌ Student not found!");
    }

    // MAIN METHOD
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college2",
                    "root",
                    "root"   // 🔴 change to your MySQL password
            );

            Scanner sc = new Scanner(System.in);
            System.out.println("✅ Connected to Database Successfully!");

            while (true) {
                System.out.println("\n=========== STUDENT REGISTRATION SYSTEM ===========");
                System.out.println("1. Register Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1: insertStudent(con, sc); break;
                    case 2: viewStudents(con); break;
                    case 3: searchStudent(con, sc); break;
                    case 4: updateStudent(con, sc); break;
                    case 5: deleteStudent(con, sc); break;
                    case 6:
                        System.out.println("👋 Thank you ! Registerd Successfully.");
                        con.close();
                        sc.close();
                        return;
                    default:
                        System.out.println("❌ Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
