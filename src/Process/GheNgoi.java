package Process;


import Database.Connect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GheNgoi {
    private String idGhe;
    private String loaiGhe;
    private Integer giaGhe;

    // Constructor mặc định
    public GheNgoi() {}

    // Constructor đầy đủ
    public GheNgoi(String idGhe, String loaiGhe, Integer giaGhe) {
        this.idGhe = idGhe;
        this.loaiGhe = loaiGhe;
        this.giaGhe = giaGhe;
    }

    // Getter và Setter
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

    public Integer getGiaGhe() {
        return giaGhe;
    }

    public void setGiaGhe(Integer giaGhe) {
        this.giaGhe = giaGhe;
    }

    // Lấy danh sách tất cả các ghế
    public List<GheNgoi> getAllGheNgoi() throws SQLException {
        List<GheNgoi> list = new ArrayList<>();
        String sql = "SELECT * FROM GheNgoi";

        try (Connection conn = new Connect().connectSQL();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new GheNgoi(
                        rs.getString("idGhe"),
                        rs.getString("loaiGhe"),
                        rs.getInt("giaGhe")
                ));
            }
        }
        return list;
    }

    // Thêm ghế mới
    public void insertGheNgoi(GheNgoi gheNgoi) throws SQLException {
        String sql = "INSERT INTO GheNgoi (idGhe, loaiGhe, giaGhe) VALUES (?, ?, ?)";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, gheNgoi.getIdGhe());
            pstmt.setString(2, gheNgoi.getLoaiGhe());
            pstmt.setInt(3, gheNgoi.getGiaGhe());
            pstmt.executeUpdate();
        }
    }

    // Cập nhật ghế
    public void updateGheNgoi(String idGheCu, GheNgoi gheNgoi) throws SQLException {
        String sql = "UPDATE GheNgoi SET idGhe = ?, loaiGhe = ?, giaGhe = ? WHERE idGhe = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, gheNgoi.getIdGhe()); // Giá trị mới của idGhe
            pstmt.setString(2, gheNgoi.getLoaiGhe());
            pstmt.setInt(3, gheNgoi.getGiaGhe());
            pstmt.setString(4, idGheCu); // Giá trị cũ của idGhe
            pstmt.executeUpdate();
        }
    }

    // Xóa ghế
    public void deleteGheNgoi(String idGhe) throws SQLException {
        String sql = "DELETE FROM GheNgoi WHERE idGhe = ?";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idGhe);
            pstmt.executeUpdate();
        }
    }
    
    // Thêm hàng loạt danh sách ghế
    public void insertBatchGheNgoi(List<GheNgoi> gheNgoiList) throws SQLException {
        String sql = "INSERT INTO GheNgoi (idGhe, loaiGhe, giaGhe) VALUES (?, ?, ?)";

        try (Connection conn = new Connect().connectSQL();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // Tắt tự động commit để tăng hiệu suất
            conn.setAutoCommit(false);

            for (GheNgoi ghe : gheNgoiList) {
                pstmt.setString(1, ghe.getIdGhe());
                pstmt.setString(2, ghe.getLoaiGhe());
                pstmt.setInt(3, ghe.getGiaGhe());
                pstmt.addBatch(); // Thêm vào batch
            }

            // Thực thi batch
            pstmt.executeBatch();

            // Commit dữ liệu sau khi thêm thành công
            conn.commit();

            System.out.println("Lưu danh sách ghế thành công!");
        } catch (SQLException ex) {
            // Rollback nếu có lỗi
            System.err.println("Lỗi khi lưu danh sách ghế: " + ex.getMessage());
            throw ex;
        }
    }
}
