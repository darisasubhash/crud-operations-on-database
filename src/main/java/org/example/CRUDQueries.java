package org.example;

import java.sql.*;
import java.util.Scanner;

public class CRUDQueries {
    public void CreateUserTable(){
        String sql="CREATE TABLE IF NOT EXISTS users(userid INT PRIMARY KEY,username VARCHAR(30))";
        try(Connection con=DBConnectionEst.getConnection()){
            Statement stmt= con.createStatement();
            int i=stmt.executeUpdate(sql);
            System.out.println(i);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void addUser(){
        Scanner scan=new Scanner((System.in));
        String sql="INSERT INTO users (userid,username) VALUES (?,?)";
        try(Connection con=DBConnectionEst.getConnection()){
            PreparedStatement pstmt=con.prepareStatement(sql);
            System.out.println("Enter userid");
            pstmt.setInt(1,scan.nextInt());
            scan.nextLine();
            System.out.println("Enter username");
            pstmt.setString(2, scan.nextLine());
            int result= pstmt.executeUpdate();
            System.out.println(result);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void fetchUserByUserId(){
        Scanner scan=new Scanner(System.in);
        String sql = "SELECT *FROM users WHERE userid=?";
        try (Connection con=DBConnectionEst.getConnection()){
            PreparedStatement pstmt = con.prepareStatement(sql);
            System.out.println("Enter the user id");
            pstmt.setInt(1,scan.nextInt());
            ResultSet result = pstmt.executeQuery();
            if(!result.isBeforeFirst()){
                System.out.println("User not available");
            }
            while(result.next()){
                System.out.println("userid : "+result.getInt("userid")+
                        " username : "+result.getString("username"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void createBookTable(){
        String sql="CREATE TABLE IF NOT EXISTS book(id INT PRIMARY KEY,title VARCHAR(30) NOT NULL, " +
                "type ENUM('FICTION','NON_FICTION','SCIENCE','HISTORY','TECHNOLOGY','MATHEMATICS','COMEDY','OTHER') " +
                "NOT NULL,available BOOLEAN DEFAULT TRUE);";
        try(Connection con=DBConnectionEst.getConnection()){
            Statement stmt= con.createStatement();
            int i=stmt.executeUpdate(sql);
            System.out.println(i);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void addBook(){
        Scanner scan=new Scanner((System.in));
        String sql="INSERT INTO book (id,title,type,available) VALUES (?,?,?,?) ";
        try(Connection con=DBConnectionEst.getConnection()){
            PreparedStatement pstmt= con.prepareStatement(sql);
            int bookId;
            while (true) {
                System.out.println("Enter book id");
                bookId = scan.nextInt();
                scan.nextLine();
                if (bookIdExists(con, bookId)) {
                    System.out.println("Book with this ID already exists  reenter bookid");
                } else {
                    break;
                }
            }
            pstmt.setInt(1, bookId);
            System.out.println("Enter book title ");
            pstmt.setString(2,scan.nextLine());
            Type type = null;
            while (type == null) {
                System.out.println("Enter Book type ( FICTION / NON_FICTION / SCIENCE / HISTORY / TECHNOLOGY / MATHEMATICS / COMEDY / OTHER )");
                try {
                    type = Type.fromString(scan.nextLine());
                    pstmt.setString(3, type.name());
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid book type reenter book type again.");
                }
            }
            pstmt.setBoolean(4,true);
            int result= pstmt.executeUpdate();
            System.out.println(result);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private boolean bookIdExists(Connection con, int id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM book WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1) > 0;
    }

    public void fetchBookByBookId(){
        Scanner scan=new Scanner((System.in));
        String sql = "SELECT *FROM book WHERE id=?";
        try(Connection con=DBConnectionEst.getConnection()){
            PreparedStatement pstmt = con.prepareStatement(sql);
            System.out.println("Enter the book id");
            pstmt.setInt(1,scan.nextInt());
            ResultSet result = pstmt.executeQuery();
            if(!result.isBeforeFirst()){
                System.out.println("book is not present");
            }
            while(result.next()){
                System.out.println("bookid : "+result.getInt("id")+
                        " bookname : "+result.getString("title")+
                        " booktype : "+result.getString("type"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void createIssueTable(){
        String sql="CREATE TABLE IF NOT EXISTS issue_record (id INT AUTO_INCREMENT PRIMARY KEY,userid INT NOT NULL, " +
                "bookid INT NOT NULL,issue_date DATE NOT NULL,return_date DATE," +
                "CONSTRAINT fk_user FOREIGN KEY (userid) REFERENCES users(userid)," +
                "CONSTRAINT fk_book FOREIGN KEY (bookid) REFERENCES book(id) );";
        try(Connection con=DBConnectionEst.getConnection()){
            Statement stmt= con.createStatement();
            int i=stmt.executeUpdate(sql);
            System.out.println(i);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void addIssueRecord(){
        Scanner scan=new Scanner(System.in);
        try(Connection con=DBConnectionEst.getConnection()){
            CallableStatement callstmt= con.prepareCall("{ CALL addRecord(?,?)}");
            System.out.println("Enter userid ");
            callstmt.setInt(1,scan.nextInt());
            System.out.println("Enter bookid ");
            callstmt.setInt(2,scan.nextInt());
            int result =callstmt.executeUpdate();
            System.out.println(result);
        } catch (SQLException e) {
            String message = e.getMessage().toLowerCase();
            if (message.contains("fk_user") || message.contains("userid")) {
                System.out.println("User is not present");
            }
            else if (message.contains("fk_book") || message.contains("bookid")) {
                System.out.println("Book is not present");
            }
            else {
                System.out.println("Database error occurred: " + e.getMessage());
            }
        }
    }
}
