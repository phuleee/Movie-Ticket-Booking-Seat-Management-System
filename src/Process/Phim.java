package Process;

import Database.Connect;
import Database.Connect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Phim {
    private String idPhim;
    private String tenPhim;
    private String daoDien;
    private String dienVien;
    private String theLoai;
    private int thoiLuong;
    private String ngonNgu;
    private Date ngayKhoiChieu;
    private String moTa;
    private byte[] anhDuLieu; // Lưu dữ liệu ảnh dưới dạng mảng byte
 
    // Constructor mặc định
    public Phim() {}

    // Constructor đầy đủ
    public Phim(String idPhim, String tenPhim, String daoDien, String dienVien, String theLoai, int thoiLuong, String ngonNgu, Date ngayKhoiChieu, String moTa, byte[] anhDuLieu) {
        this.idPhim = idPhim;
        this.tenPhim = tenPhim;
        this.daoDien = daoDien;
        this.dienVien = dienVien;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.ngonNgu = ngonNgu;
        this.ngayKhoiChieu = ngayKhoiChieu;
        this.moTa = moTa;
        this.anhDuLieu = anhDuLieu;
    }


    // Getter và Setter
    public String getIdPhim() {
        return idPhim;
    }

    public void setIdPhim(String idPhim) {
        this.idPhim = idPhim;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }

    public String getDaoDien() {
        return daoDien;
    }

    public void setDaoDien(String daoDien) {
        this.daoDien = daoDien;
    }

    public String getDienVien() {
        return dienVien;
    }

    public void setDienVien(String dienVien) {
        this.dienVien = dienVien;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public int getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }

    public String getNgonNgu() {
        return ngonNgu;
    }

    public void setNgonNgu(String ngonNgu) {
        this.ngonNgu = ngonNgu;
    }

    public Date getNgayKhoiChieu() {
        return ngayKhoiChieu;
    }

    public void setNgayKhoiChieu(Date ngayKhoiChieu) {
        this.ngayKhoiChieu = ngayKhoiChieu;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
    
    // Getter và Setter cho anhDuLieu
    public byte[] getAnhDuLieu() {
        return anhDuLieu;
    }

    public void setAnhDuLieu(byte[] anhDuLieu) {
        this.anhDuLieu = anhDuLieu;
    }

    // Lấy danh sách tất cả các phim
    public List<Phim> getAllPhim() throws SQLException {
        List<Phim> list = new ArrayList<>();
        String sql = "SELECT * FROM Phim";

        try (Connection conn = new Connect().connectSQL();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Phim(
                        rs.getString("idPhim"),
                        rs.getString("tenPhim"),
                        rs.getString("daoDien"),
                        rs.getString("dienVien"),
                        rs.getString("theLoai"),
                        rs.getInt("thoiLuong"),
                        rs.getString("ngonNgu"),
                        rs.getDate("ngayKhoiChieu"),
                        rs.getString("moTa"),
                        rs.getBytes("Anh") // Lấy dữ liệu ảnh
                ));
            }
        }
        return list;
    }


    // Thêm phim mới
    public void insertPhim(Phim phim) throws SQLException {
        String sql = "INSERT INTO Phim (idPhim, tenPhim, daoDien, dienVien, theLoai, thoiLuong, ngonNgu, ngayKhoiChieu, moTa, Anh) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, phim.getIdPhim());
            pstmt.setString(2, phim.getTenPhim());
            pstmt.setString(3, phim.getDaoDien());
            pstmt.setString(4, phim.getDienVien());
            pstmt.setString(5, phim.getTheLoai());
            pstmt.setInt(6, phim.getThoiLuong());
            pstmt.setString(7, phim.getNgonNgu());
            pstmt.setDate(8, phim.getNgayKhoiChieu());
            pstmt.setString(9, phim.getMoTa());
            pstmt.setBytes(10, phim.getAnhDuLieu()); // Lưu ảnh dưới dạng mảng byte
            pstmt.executeUpdate();
        }
    }


    // Cập nhật phim
    public void updatePhim(String idPhimCu, Phim phim) throws SQLException {
        String sql = "UPDATE Phim SET idPhim = ?, tenPhim = ?, daoDien = ?, dienVien = ?, theLoai = ?, thoiLuong = ?, ngonNgu = ?, ngayKhoiChieu = ?, moTa = ?, Anh = ? WHERE idPhim = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, phim.getIdPhim()); // Giá trị mới của idPhim
            pstmt.setString(2, phim.getTenPhim());
            pstmt.setString(3, phim.getDaoDien());
            pstmt.setString(4, phim.getDienVien());
            pstmt.setString(5, phim.getTheLoai());
            pstmt.setInt(6, phim.getThoiLuong());
            pstmt.setString(7, phim.getNgonNgu());
            pstmt.setDate(8, phim.getNgayKhoiChieu());
            pstmt.setString(9, phim.getMoTa());
            pstmt.setBytes(10, phim.getAnhDuLieu());
            pstmt.setString(11, idPhimCu); // Điều kiện WHERE dùng idPhim hiện tại
            pstmt.executeUpdate();
        }
    }



    // Xóa phim
    public void deletePhim(String idPhim) throws SQLException {
        String sql = "DELETE FROM Phim WHERE idPhim = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idPhim);
            pstmt.executeUpdate();
        }
    }
}
