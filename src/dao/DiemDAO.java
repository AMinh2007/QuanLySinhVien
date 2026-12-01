
package dao;

import database.DBConnection;
import model.Diem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiemDAO {

    // Lấy toàn bộ danh sách điểm
    public List<Diem> getAll() throws SQLException {
        List<Diem> list = new ArrayList<>();

        String sql = "SELECT * FROM Diem";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Diem d = new Diem(
                    rs.getString("MaSV"),
                    rs.getString("MaMH"),
                    rs.getInt("HocKy"),
                    rs.getString("NamHoc"),
                    rs.getDouble("DiemQT"),
                    rs.getDouble("DiemThi"),
                    rs.getDouble("DiemTongKet")
                );

                list.add(d);
            }
        }

        return list;
    }

    // Thêm điểm
    public boolean insert(Diem d) throws SQLException {
        String sql = "INSERT INTO Diem "
                + "(MaSV, MaMH, HocKy, NamHoc, "
                + "DiemQT, DiemThi, DiemTongKet) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getMaSV());
            ps.setString(2, d.getMaMH());
            ps.setInt(3, d.getHocKy());
            ps.setString(4, d.getNamHoc());
            ps.setDouble(5, d.getDiemQT());
            ps.setDouble(6, d.getDiemThi());
            ps.setDouble(7, d.getDiemTongKet());

            return ps.executeUpdate() > 0;
        }
    }

    // Sửa điểm
    public boolean update(Diem d) throws SQLException {
        String sql = "UPDATE Diem SET "
                + "DiemQT=?, DiemThi=?, DiemTongKet=? "
                + "WHERE MaSV=? AND MaMH=? "
                + "AND HocKy=? AND NamHoc=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, d.getDiemQT());
            ps.setDouble(2, d.getDiemThi());
            ps.setDouble(3, d.getDiemTongKet());
            ps.setString(4, d.getMaSV());
            ps.setString(5, d.getMaMH());
            ps.setInt(6, d.getHocKy());
            ps.setString(7, d.getNamHoc());

            return ps.executeUpdate() > 0;
        }
    }

    // Xóa điểm
    public boolean delete(String maSV, String maMH,
                          int hocKy, String namHoc) throws SQLException {

        String sql = "DELETE FROM Diem "
                + "WHERE MaSV=? AND MaMH=? "
                + "AND HocKy=? AND NamHoc=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maSV);
            ps.setString(2, maMH);
            ps.setInt(3, hocKy);
            ps.setString(4, namHoc);

            return ps.executeUpdate() > 0;
        }
    }

    // Tìm kiếm điểm theo mã sinh viên hoặc mã môn học
    public List<Diem> search(String keyword) throws SQLException {
        List<Diem> list = new ArrayList<>();

        String sql = "SELECT * FROM Diem "
                + "WHERE MaSV LIKE ? OR MaMH LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Diem d = new Diem(
                        rs.getString("MaSV"),
                        rs.getString("MaMH"),
                        rs.getInt("HocKy"),
                        rs.getString("NamHoc"),
                        rs.getDouble("DiemQT"),
                        rs.getDouble("DiemThi"),
                        rs.getDouble("DiemTongKet")
                    );

                    list.add(d);
                }
            }
        }

        return list;
    }
}
