/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author macon
 */
public class sqlphim {
    private Connection conn;
    
    // Phương thức kết nối CSDL
    public Connection connectSQL() throws SQLException {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=QLRapPhim;encrypt=false";
            String user = "sa";
            String password = "12345";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn =  DriverManager.getConnection(url, user, password);
            return conn;
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Kết nối CSDL thất bại", "Thông báo", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    public void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
                
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}



