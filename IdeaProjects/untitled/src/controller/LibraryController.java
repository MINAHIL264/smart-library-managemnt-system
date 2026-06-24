package controller;

import java.sql.*;

public class LibraryController {
    // Database connection details
    private String url = "jdbc:mysql://localhost:3306/smart_library";
    private String user = "root";
    private String password = "admin123";

    private Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("Database Connection Failed! Error: " + e.getMessage());
            return null;
        }
    }


    public void returnBook(int bookId) {
        Connection conn = connect();
        if (conn == null) return;

        try {

            String query = "SELECT * FROM transactions WHERE book_id = ? AND return_date IS NULL";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, bookId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                String updateQuery = "UPDATE transactions SET return_date = CURDATE() WHERE book_id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("No active issue record found for this Book ID.");
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Login Method
    // Naya Login Method jo Role (String) return karega
    public String loginUser(String username, String password) {
        Connection conn = connect();
        if (conn == null) return null;
        try {
            String query = "SELECT role FROM users WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role"); // Database se role fetch karein
                conn.close();
                return role;
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Agar login fail hua
    }

    // View All Books Method
    public void viewBooks() {
        Connection conn = connect();
        if (conn == null) return;
        try {
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM books");

            System.out.println("Book ID\tTitle\tAuthor\tStatus");
            while (rs.next()) {

                System.out.println(rs.getInt("book_id") + "\t" +
                        rs.getString("title") + "\t" +
                        rs.getString("author") + "\t" +
                        rs.getString("status"));
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Add New Book Method
    public void addBook(String title, String author) {
        Connection conn = connect();
        if (conn == null) return;
        try {
            String query = "INSERT INTO books (title, author, status) VALUES (?, ?, 'Available')";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.executeUpdate();
            System.out.println("Book added successfully!");
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Issue Book Method
    public void issueBook(int bookId, String username) {
        Connection conn = connect();
        if (conn == null) return;
        try {
            String query = "INSERT INTO transactions (book_id, username, issue_date) VALUES (?, ?, CURDATE())";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, bookId);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
            conn.close();
            System.out.println("Book issued successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}