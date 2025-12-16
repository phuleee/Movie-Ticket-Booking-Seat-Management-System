/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Process;

import Database.Connect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LichCongChieu {
    private int idLichCongChieu; // Chuyển thành kiểu int vì IDENTITY trả về số nguyên
    private String tenRapChieu;
    private Date ngayChieu;
    private String idPhim;
    private String gioChieu;
    private String idPhong;

    // Constructor mặc định
    public LichCongChieu() {}

    // Constructor đầy đủ
    public LichCongChieu(int idLichCongChieu, String tenRapChieu, Date ngayChieu, String idPhim, String gioChieu, String idPhong) {
        this.idLichCongChieu = idLichCongChieu;
        this.tenRapChieu = tenRapChieu;
        this.ngayChieu = ngayChieu;
        this.idPhim = idPhim;
        this.gioChieu = gioChieu;
        this.idPhong = idPhong;
    }

    // Getter và Setter
    public int getIdLichCongChieu() {
        return idLichCongChieu;
    }

    public void setIdLichCongChieu(int idLichCongChieu) {
        this.idLichCongChieu = idLichCongChieu;
    }

    public String getTenRapChieu() {
        return tenRapChieu;
    }

    public void setTenRapChieu(String tenRapChieu) {
        this.tenRapChieu = tenRapChieu;
    }

    public Date getNgayChieu() {
        return ngayChieu;
    }

    public void setNgayChieu(Date ngayChieu) {
        this.ngayChieu = ngayChieu;
    }

    public String getIdPhim() {
        return idPhim;
    }

    public void setIdPhim(String idPhim) {
        this.idPhim = idPhim;
    }

    public String getGioChieu() {
        return gioChieu;
    }

    public void setGioChieu(String gioChieu) {
        this.gioChieu = gioChieu;
    }

    public String getIdPhong() {
        return idPhong;
    }

    public void setIdPhong(String idPhong) {
        this.idPhong = idPhong;
    }

    // Lấy danh sách tất cả các lịch
    public List<LichCongChieu> getAllLichCongChieu() throws SQLException {
        List<LichCongChieu> list = new ArrayList<>();
        String sql = "SELECT * FROM LichCongChieu";

        try (Connection conn = new Connect().connectSQL();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new LichCongChieu(
                        rs.getInt("idLichCongChieu"), // IDENTITY trả về số nguyên
                        rs.getString("tenRapChieu"),
                        rs.getDate("ngayChieu"),
                        rs.getString("idPhim"),
                        rs.getString("gioChieu"),
                        rs.getString("idPhong")
                ));
            }
        }
        return list;
    }

    // Thêm lịch mới
    public void insertLichCongChieu(LichCongChieu lichCongChieu) throws SQLException {
        String sql = "INSERT INTO LichCongChieu (tenRapChieu, ngayChieu, idPhim, gioChieu, idPhong) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, lichCongChieu.getTenRapChieu());
            pstmt.setDate(2, lichCongChieu.getNgayChieu());
            pstmt.setString(3, lichCongChieu.getIdPhim());
            pstmt.setString(4, lichCongChieu.getGioChieu());
            pstmt.setString(5, lichCongChieu.getIdPhong());
            pstmt.executeUpdate();
        }
    }

    // Cập nhật lịch chiếu
    public void updateLichCongChieu(int idLichCongChieuCu, LichCongChieu lichCongChieu) throws SQLException {
        String sql = "UPDATE LichCongChieu SET tenRapChieu = ?, ngayChieu = ?, idPhim = ?, gioChieu = ?, idPhong = ? WHERE idLichCongChieu = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, lichCongChieu.getTenRapChieu());
            pstmt.setDate(2, lichCongChieu.getNgayChieu());
            pstmt.setString(3, lichCongChieu.getIdPhim());
            pstmt.setString(4, lichCongChieu.getGioChieu());
            pstmt.setString(5, lichCongChieu.getIdPhong());
            pstmt.setInt(6, idLichCongChieuCu); // Điều kiện WHERE với ID cũ
            pstmt.executeUpdate();
        }
    }

    // Xóa lịch chiếu
    public void deleteLichCongChieu(int idLichCongChieu) throws SQLException {
        String sql = "DELETE FROM LichCongChieu WHERE idLichCongChieu = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idLichCongChieu);
            pstmt.executeUpdate();
        }
    }
}

