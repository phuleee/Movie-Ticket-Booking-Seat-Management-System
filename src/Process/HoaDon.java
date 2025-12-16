package Process;

import Database.Connect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoaDon {
    private int idHoaDon;
    private int idUser; // Đổi từ String sang int để phù hợp với kiểu dữ liệu trong bảng
    private String tenPhim;
    private String theLoai;
    private int thoiLuong;
    private String tenRapChieu;
    private Date ngayChieu;
    private String gioChieu;
    private String idPhong;
    private String loaiPhong;
    private String idGhe;
    private String loaiGhe;
    private int giaGhe;
    private Timestamp thoiDiemThanhToan;

    // Constructor mặc định
    public HoaDon() {}

    // Constructor đầy đủ
    public HoaDon(int idHoaDon, int idUser, String tenPhim, String theLoai, int thoiLuong, String tenRapChieu,
                  Date ngayChieu, String gioChieu, String idPhong, String loaiPhong, String idGhe, String loaiGhe,
                  int giaGhe, Timestamp thoiDiemThanhToan) {
        this.idHoaDon = idHoaDon;
        this.idUser = idUser;
        this.tenPhim = tenPhim;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.tenRapChieu = tenRapChieu;
        this.ngayChieu = ngayChieu;
        this.gioChieu = gioChieu;
        this.idPhong = idPhong;
        this.loaiPhong = loaiPhong;
        this.idGhe = idGhe;
        this.loaiGhe = loaiGhe;
        this.giaGhe = giaGhe;
        this.thoiDiemThanhToan = thoiDiemThanhToan;
    }

    // Getter và Setter
    public int getIdHoaDon() {
        return idHoaDon;
    }

    public void setIdHoaDon(int idHoaDon) {
        this.idHoaDon = idHoaDon;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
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

    public String getLoaiPhong() {
        return loaiPhong;
    }

    public void setLoaiPhong(String loaiPhong) {
        this.loaiPhong = loaiPhong;
    }

    public String getIdGhe() {
        return idGhe;
    }

    public void setIdGhe(String idGhe) {
        this.idGhe = idGhe;
    }

    public String getLoaiGhe() {
        return loaiGhe;
    }

    public void setLoaiGhe(String loaiGhe) {
        this.loaiGhe = loaiGhe;
    }

    public int getGiaGhe() {
        return giaGhe;
    }

    public void setGiaGhe(int giaGhe) {
        this.giaGhe = giaGhe;
    }

    public Timestamp getThoiDiemThanhToan() {
        return thoiDiemThanhToan;
    }

    public void setThoiDiemThanhToan(Timestamp thoiDiemThanhToan) {
        this.thoiDiemThanhToan = thoiDiemThanhToan;
    }

    // Lấy danh sách tất cả các hóa đơn
    public List<HoaDon> getAllHoaDon() throws SQLException {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon";

        try (Connection conn = new Connect().connectSQL();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new HoaDon(
                        rs.getInt("idHoaDon"),
                        rs.getInt("id"),
                        rs.getString("tenPhim"),
                        rs.getString("theLoai"),
                        rs.getInt("thoiLuong"),
                        rs.getString("tenRapChieu"),
                        rs.getDate("ngayChieu"),
                        rs.getString("gioChieu"),
                        rs.getString("idPhong"),
                        rs.getString("loaiPhong"),
                        rs.getString("idGhe"),
                        rs.getString("loaiGhe"),
                        rs.getInt("giaGhe"),
                        rs.getTimestamp("thoiDiemThanhToan")
                ));
            }
        }
        return list;
    }

    // Lấy danh sách hóa đơn theo ID người dùng
    public List<HoaDon> getHoaDonByUserId(int userId) throws SQLException {
        List<HoaDon> danhSachHoaDon = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon WHERE id = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    danhSachHoaDon.add(new HoaDon(
                            rs.getInt("idHoaDon"),
                            rs.getInt("id"),
                            rs.getString("tenPhim"),
                            rs.getString("theLoai"),
                            rs.getInt("thoiLuong"),
                            rs.getString("tenRapChieu"),
                            rs.getDate("ngayChieu"),
                            rs.getString("gioChieu"),
                            rs.getString("idPhong"),
                            rs.getString("loaiPhong"),
                            rs.getString("idGhe"),
                            rs.getString("loaiGhe"),
                            rs.getInt("giaGhe"),
                            rs.getTimestamp("thoiDiemThanhToan")
                    ));
                }
            }
        }
        return danhSachHoaDon;
    }
}
