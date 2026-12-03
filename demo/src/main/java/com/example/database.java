package com.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class database {
    private String url = "jdbc:sqlserver://localhost:1433;databaseName=tests;encrypt=true;trustServerCertificate=true;";
    private String user = "java_user1";
    private String password = "12345678";

    public void InserName(){
        String sql = "INSERT INTO objectss(Names) VALUES(?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
            pstmt.setString(1, "Иван");
            int rowsInserted = pstmt.executeUpdate();
            System.out.println(rowsInserted);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void ShowColomn(){
        String sql = "SELECT * FROM objectss";
        try(Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery())
        {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " +  rs.getString("Names"));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void Transaction() {
        String sql1 = "UPDATE objectss SET Names = 'Вася' WHERE id % 2 = 0";
        String sql2 = "UPDATE objectss SET Names = 'Макс' WHERE id % 2 != 0";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt1 = conn.prepareStatement(sql1);
                PreparedStatement pstmt2 = conn.prepareStatement(sql2)) {

                pstmt1.executeUpdate();
                pstmt2.executeUpdate();

                conn.commit();
                System.out.println("Транзакция выполнена!");
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
