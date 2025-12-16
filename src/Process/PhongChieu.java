/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;


import Database.Connect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author co091
 */
public class PhongChieu {
    private String idPhong;
    private String loaiPhong;
    
    // Constructor mặc định
    public PhongChieu() {}
    
    // Constructor đầy đủ
    public PhongChieu(String idPhong, String loaiPhong) {
        this.idPhong = idPhong;
        this.loaiPhong = loaiPhong;
    }
    
    // Getter và Setter
    public String getIdPhong() {
        return idPhong;
    }

    public void setIdPhong(String idPhong) {
        this.idPhong = idPhong;
    }

    public String getLoaiPhong() {
        return loaiPhong;
    }

    public void setLoaiPhong(String loaiPhong) {
        this.loaiPhong = loaiPhong;
    }
    
    // Lấy danh sách tất cả các phòng
    public List<PhongChieu> getAllPhongChieu() throws SQLException {
        List<PhongChieu> list = new ArrayList<>();
        String sql = "SELECT * FROM PhongChieu";

        try (Connection conn = new Connect().connectSQL();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new PhongChieu(
                        rs.getString("idPhong"),
                        rs.getString("loaiPhong")
                ));
            }
        }
        return list;
    }
    
    // Thêm phòng mới
    public void insertPhongChieu(PhongChieu phongChieu) throws SQLException {
        String sql = "INSERT INTO PhongChieu (idPhong, loaiPhong) VALUES (?, ?)";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, phongChieu.getIdPhong());
            pstmt.setString(2, phongChieu.getLoaiPhong());
            pstmt.executeUpdate();
        }
    }


    // Cập nhật phòng
    public void updatePhongChieu(String idPhongCu, PhongChieu phongChieu) throws SQLException {
        String sql = "UPDATE PhongChieu SET idPhong = ?, loaiPhong = ? WHERE idPhong = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, phongChieu.getIdPhong()); // Giá trị mới của idPhong
            pstmt.setString(2, phongChieu.getLoaiPhong());
            pstmt.setString(3, idPhongCu);
            pstmt.executeUpdate();
        }
    }

    // Xóa 
    public void deletePhongChieu(String idPhong) throws SQLException {
        String sql = "DELETE FROM PhongChieu WHERE idPhong = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idPhong);
            pstmt.executeUpdate();
        }
    }
}
