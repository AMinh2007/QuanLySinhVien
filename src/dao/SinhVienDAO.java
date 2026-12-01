
package dao;

import database.DBConnection;
import model.SinhVien;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {

    // 1. Lấy toàn bộ danh sách sinh viên
    public List<SinhVien> getAll() throws SQLException {
        List<SinhVien> list = new ArrayList<>();

        String sql = "SELECT * FROM SinhVien";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SinhVien sv = new SinhVien(
                    rs.getString("MaSV"),
                    rs.getString("HoTen"),
                    rs.getDate("NgaySinh").toString(),
                    rs.getString("GioiTinh"),
                    rs.getString("DiaChi"),
                    rs.getString("Lop")
                );

                list.add(sv);
            }
        }

        return list;
    }

    // 2. Thêm sinh viên
    public boolean insert(SinhVien sv) throws SQLException {
        String sql = "INSERT INTO SinhVien "
                + "(MaSV, HoTen, NgaySinh, GioiTinh, DiaChi, Lop) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sv.getMaSV());
            ps.setString(2, sv.getHoTen());
            ps.setDate(3, Date.valueOf(sv.getNgaySinh()));
            ps.setString(4, sv.getGioiTinh());
            ps.setString(5, sv.getDiaChi());
            ps.setString(6, sv.getLop());

            return ps.executeUpdate() > 0;
        }
    }

    // 3. Sửa thông tin sinh viên
    public boolean update(SinhVien sv) throws SQLException {
        String sql = "UPDATE SinhVien SET "
                + "HoTen=?, NgaySinh=?, GioiTinh=?, "
                + "DiaChi=?, Lop=? WHERE MaSV=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sv.getHoTen());
            ps.setDate(2, Date.valueOf(sv.getNgaySinh()));
            ps.setString(3, sv.getGioiTinh());
            ps.setString(4, sv.getDiaChi());
            ps.setString(5, sv.getLop());
            ps.setString(6, sv.getMaSV());

            return ps.executeUpdate() > 0;
        }
    }

    // 4. Xóa sinh viên
    public boolean delete(String maSV) throws SQLException {
        String sql = "DELETE FROM SinhVien WHERE MaSV=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maSV);

            return ps.executeUpdate() > 0;
        }
    }

    // 5. Tìm kiếm sinh viên theo mã hoặc họ tên
    public List<SinhVien> search(String keyword) throws SQLException {
        List<SinhVien> list = new ArrayList<>();

        String sql = "SELECT * FROM SinhVien "
                + "WHERE MaSV LIKE ? OR HoTen LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SinhVien sv = new SinhVien(
                        rs.getString("MaSV"),
                        rs.getString("HoTen"),
                        rs.getDate("NgaySinh").toString(),
                        rs.getString("GioiTinh"),
                        rs.getString("DiaChi"),
                        rs.getString("Lop")
                    );

                    list.add(sv);
                }
            }
        }

        return list;
    }
}
