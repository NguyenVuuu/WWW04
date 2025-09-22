package iuh.fit.bai06phannguyenvu_tuan05.dao;

import iuh.fit.bai06phannguyenvu_tuan05.model.TinTuc;
import iuh.fit.bai06phannguyenvu_tuan05.util.DBUtil;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DanhSachTinTucQuanLy {
    private DBUtil dbUtil;

    public DanhSachTinTucQuanLy(DataSource dataSource) {
        dbUtil = new DBUtil(dataSource);
    }

    public List<TinTuc> getTinTheoDanhMuc(int madm) {
        List<TinTuc> tinTucList = new ArrayList<>();
        String sql = "SELECT * FROM TINTUC";
        if (madm > 0) {
            sql += " WHERE MADM=?";
        }
        try (Connection connection = dbUtil.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            if (madm > 0) {
                ps.setInt(1, madm);
            }
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    TinTuc tinTuc = new TinTuc(
                            rs.getInt("MATT"),
                            rs.getString("TIEUDE"),
                            rs.getString("NOIDUNGTT"),
                            rs.getString("LIENKET"),
                            rs.getInt("MADM")
                    );
                    tinTucList.add(tinTuc);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return tinTucList;
    }

    public boolean themTin(TinTuc t) {
        String sql = "INSERT INTO TINTUC (TIEUDE, NOIDUNGTT, LIENKET, MADM) VALUES (?, ?, ?, ?)";
        try (Connection c = dbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, t.getTieude());
            ps.setString(2, t.getNoidungtt());
            ps.setString(3, t.getLienket());
            if (t.getMadm() > 0) ps.setInt(4, t.getMadm());
            else ps.setNull(4, Types.INTEGER);
            int r = ps.executeUpdate();
            return r > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Xóa tin theo MATT
    public boolean xoaTin(int matt) {
        String sql = "DELETE FROM TINTUC WHERE MATT = ?";
        try (Connection c = dbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, matt);
            int r = ps.executeUpdate();
            return r > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy danh sách danh mục để hiển thị select
    public List<String[]> getDanhSachDanhMuc() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT MADM, TENDANHMUC FROM DANHMUC";
        try (Connection c = dbUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new String[]{String.valueOf(rs.getInt("MADM")), rs.getString("TENDANHMUC")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean capNhatTin(TinTuc t) {
        String sql = "UPDATE TINTUC SET TIEUDE = ?, NOIDUNGTT = ?, LIENKET = ?, MADM = ? WHERE MATT = ?";
        try (Connection conn = dbUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getTieude());
            ps.setString(2, t.getNoidungtt());
            ps.setString(3, t.getLienket());
            ps.setInt(4, t.getMadm());
            ps.setInt(5, t.getMatt());

            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
