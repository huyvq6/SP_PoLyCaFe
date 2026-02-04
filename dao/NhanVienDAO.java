package com.example.polyshop.dao;

import com.example.polyshop.entity.NhanVien;
import com.example.polyshop.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;
public class NhanVienDAO {
    public List<NhanVien> getAll() {
        List<NhanVien> lst = new ArrayList<>();
        String sql = "SELECT Id, Ma, Ten, TenDem, Ho, GioiTinh, NgaySinh, DiaChi, Sdt, MatKhau, IdCH, IdCV, IdGuiBC, TrangThai FROM NhanVien";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setId(rs.getInt(1));
                nv.setMa(rs.getString(2));
                nv.setTen(rs.getString(3));
                nv.setTenDem(rs.getString(4));
                nv.setHo(rs.getString(5));
                nv.setGioiTinh(rs.getString(6));
                nv.setNgaySinh(rs.getDate(7));
                nv.setDiaChi(rs.getString(8));
                nv.setSdt(rs.getString(9));
                nv.setMatKhau(rs.getString(10));
                nv.setIdCH(rs.getInt(11));
                nv.setIdCV(rs.getInt(12));
                nv.setIdGuiBC(rs.getInt(13));
                nv.setTrangThai(rs.getInt(14));
                lst.add(nv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lst;
    }

    public boolean add(NhanVien nv) {
        String sql = "INSERT INTO NhanVien (Ma, Ten, TenDem, Ho, GioiTinh, NgaySinh, DiaChi, Sdt, MatKhau, IdCH, IdCV, IdGuiBC, TrangThai) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nv.getMa());
            ps.setString(2, nv.getTen());
            ps.setString(3, nv.getTenDem());
            ps.setString(4, nv.getHo());
            ps.setString(5, nv.getGioiTinh());
            ps.setDate(6, new Date(nv.getNgaySinh().getTime()));
            ps.setString(7, nv.getDiaChi());
            ps.setString(8, nv.getSdt());
            ps.setString(9, nv.getMatKhau());
            ps.setInt(10, nv.getIdCH());
            ps.setInt(11, nv.getIdCV());
            ps.setInt(12, nv.getIdGuiBC());
            ps.setInt(13, nv.getTrangThai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(NhanVien nv) {
        String sql = "UPDATE NhanVien SET Ma = ?, Ten = ?, TenDem = ?, Ho = ?, GioiTinh = ?, NgaySinh = ?, DiaChi = ?, Sdt = ?, MatKhau = ?, IdCH = ?, IdCV = ?, IdGuiBC = ?, TrangThai = ? WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nv.getMa());
            ps.setString(2, nv.getTen());
            ps.setString(3, nv.getTenDem());
            ps.setString(4, nv.getHo());
            ps.setString(5, nv.getGioiTinh());
            ps.setDate(6, new Date(nv.getNgaySinh().getTime()));
            ps.setString(7, nv.getDiaChi());
            ps.setString(8, nv.getSdt());
            ps.setString(9, nv.getMatKhau());
            ps.setInt(10, nv.getIdCH());
            ps.setInt(11, nv.getIdCV());
            ps.setInt(12, nv.getIdGuiBC());
            ps.setInt(13, nv.getTrangThai());
            ps.setInt(14, nv.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM NhanVien WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public NhanVien getById(int id) {
        String sql = "SELECT Id, Ma, Ten, TenDem, Ho, GioiTinh, NgaySinh, DiaChi, Sdt, MatKhau, IdCH, IdCV, IdGuiBC, TrangThai FROM NhanVien WHERE Id = ?";
        try (Connection cn = DBConnect.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setId(rs.getInt(1));
                nv.setMa(rs.getString(2));
                nv.setTen(rs.getString(3));
                nv.setTenDem(rs.getString(4));
                nv.setHo(rs.getString(5));
                nv.setGioiTinh(rs.getString(6));
                nv.setNgaySinh(rs.getDate(7));
                nv.setDiaChi(rs.getString(8));
                nv.setSdt(rs.getString(9));
                nv.setMatKhau(rs.getString(10));
                nv.setIdCH(rs.getInt(11));
                nv.setIdCV(rs.getInt(12));
                nv.setIdGuiBC(rs.getInt(13));
                nv.setTrangThai(rs.getInt(14));
                return nv;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
