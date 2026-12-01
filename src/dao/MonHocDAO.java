
package dao;

import database.DBConnection;
import model.MonHoc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MonHocDAO {

    // Lấy toàn bộ danh sách môn học
    public List<MonHoc> getAll() throws SQLException {
        List<MonHoc> list = new ArrayList<>();

        String sql = "SELECT * FROM MonHoc";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MonHoc mh = new MonHoc(
                        rs.getString("MaMH"),
                        rs.getString("TenMH"),
                        rs.getInt("SoTinChi"),
                        rs.getString("MoTa")
                );

                list.add(mh);
            }
        }

        return list;
    }

    // Thêm môn học
    public boolean insert(MonHoc mh) throws SQLException {
        String sql = "INSERT INTO MonHoc "
                + "(MaMH, TenMH, SoTinChi, MoTa) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mh.getMaMH());
            ps.setString(2, mh.getTenMH());
            ps.setInt(3, mh.getSoTinChi());
            ps.setString(4, mh.getMoTa());

            return ps.executeUpdate() > 0;
        }
    }

    // Sửa môn học
    public boolean update(MonHoc mh) throws SQLException {
        String sql = "UPDATE MonHoc SET "
                + "TenMH=?, SoTinChi=?, MoTa=? "
                + "WHERE MaMH=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mh.getTenMH());
            ps.setInt(2, mh.getSoTinChi());
            ps.setString(3, mh.getMoTa());
            ps.setString(4, mh.getMaMH());

            return ps.executeUpdate() > 0;
        }
    }

    // Xóa môn học
    public boolean delete(String maMH) throws SQLException {
        String sql = "DELETE FROM MonHoc WHERE MaMH=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maMH);

            return ps.executeUpdate() > 0;
        }
    }

    // Tìm kiếm môn học
    public List<MonHoc> search(String keyword) throws SQLException {
        List<MonHoc> list = new ArrayList<>();

        String sql = "SELECT * FROM MonHoc "
                + "WHERE MaMH LIKE ? OR TenMH LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MonHoc mh = new MonHoc(
                            rs.getString("MaMH"),
                            rs.getString("TenMH"),
                            rs.getInt("SoTinChi"),
                            rs.getString("MoTa")
                    );

                    list.add(mh);
                }
            }
        }

        return list;
    }
}
