package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Connect {
    private Connection conn;

    // Phương thức kết nối CSDL
    public Connection connectSQL() throws SQLException {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=QLRapPhim;encrypt=false";
            String user = "sa";
            String password = "12345";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            return DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Kết nối CSDL thất bại", "Thông báo", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // Phương thức đóng kết nối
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
