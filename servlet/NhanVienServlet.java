package com.example.polyshop.servlet;

import com.example.polyshop.dao.NhanVienDAO;
import com.example.polyshop.entity.NhanVien;
import com.example.polyshop.dao.CuaHangDAO;
import com.example.polyshop.entity.CuaHang;
import com.example.polyshop.dao.ChucVuDAO;
import com.example.polyshop.entity.ChucVu;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet(name = "NhanVienServlet", value = {
        "/admin/nhan-vien/hien-thi",
        "/admin/nhan-vien/add",
        "/admin/nhan-vien/update",
        "/admin/nhan-vien/remove",
        "/admin/nhan-vien/detail"
})
public class NhanVienServlet extends HttpServlet {
    private NhanVienDAO dao = new NhanVienDAO();
    private CuaHangDAO cuaHangDAO = new CuaHangDAO();
    private ChucVuDAO chucVuDAO = new ChucVuDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            request.setAttribute("lst", dao.getAll());
            request.getRequestDispatcher("/admin/nhanvien-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            List<CuaHang> cuaHangList = cuaHangDAO.getAll();
            List<ChucVu> chucVuList = chucVuDAO.getAll();
            request.setAttribute("cuaHangList", cuaHangList);
            request.setAttribute("chucVuList", chucVuList);
            request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                NhanVien nv = dao.getById(Integer.parseInt(id));
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                request.setAttribute("nhanVien", nv);
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/nhanvien-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/nhan-vien/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                NhanVien nv = dao.getById(Integer.parseInt(id));
                request.setAttribute("nhanVien", nv);
                request.getRequestDispatcher("/admin/nhanvien-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.getRequestDispatcher("/admin/nhanvien-list.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (uri.contains("/add")) {
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");
            String tenDem = request.getParameter("tenDem");
            String ho = request.getParameter("ho");
            String gioiTinh = request.getParameter("gioiTinh");
            String ngaySinhStr = request.getParameter("ngaySinh");
            String diaChi = request.getParameter("diaChi");
            String sdt = request.getParameter("sdt");
            String matKhau = request.getParameter("matKhau");
            String idCH = request.getParameter("idCH");
            String idCV = request.getParameter("idCV");
            String idGuiBC = request.getParameter("idGuiBC");
            String trangThai = request.getParameter("trangThai");

            if (ma == null || ma.isEmpty() || ten == null || ten.isEmpty() || matKhau == null || matKhau.isEmpty() ||
                    idCH == null || idCH.isEmpty() || idCV == null || idCV.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ mã, tên, mật khẩu, cửa hàng và chức vụ!");
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
                return;
            }

            try {
                NhanVien nv = new NhanVien();
                nv.setMa(ma);
                nv.setTen(ten);
                nv.setTenDem(tenDem != null ? tenDem : "");
                nv.setHo(ho != null ? ho : "");
                nv.setGioiTinh(gioiTinh != null ? gioiTinh : "Nam");
                nv.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : new Date());
                nv.setDiaChi(diaChi != null ? diaChi : "");
                nv.setSdt(sdt != null ? sdt : "");
                nv.setMatKhau(matKhau);
                nv.setIdCH(Integer.parseInt(idCH));
                nv.setIdCV(Integer.parseInt(idCV));
                nv.setIdGuiBC(idGuiBC != null && !idGuiBC.isEmpty() ? Integer.parseInt(idGuiBC) : 0);
                nv.setTrangThai(trangThai != null && !trangThai.isEmpty() ? Integer.parseInt(trangThai) : 1);

                if (dao.add(nv)) {
                    response.sendRedirect("/admin/nhan-vien/hien-thi");
                } else {
                    request.setAttribute("error", "Thêm nhân viên thất bại! Mã có thể đã tồn tại.");
                    List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                    List<ChucVu> chucVuList = chucVuDAO.getAll();
                    request.setAttribute("cuaHangList", cuaHangList);
                    request.setAttribute("chucVuList", chucVuList);
                    request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu!");
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.getRequestDispatcher("/admin/nhanvien-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String ma = request.getParameter("ma");
            String ten = request.getParameter("ten");
            String tenDem = request.getParameter("tenDem");
            String ho = request.getParameter("ho");
            String gioiTinh = request.getParameter("gioiTinh");
            String ngaySinhStr = request.getParameter("ngaySinh");
            String diaChi = request.getParameter("diaChi");
            String sdt = request.getParameter("sdt");
            String matKhau = request.getParameter("matKhau");
            String idCH = request.getParameter("idCH");
            String idCV = request.getParameter("idCV");
            String idGuiBC = request.getParameter("idGuiBC");
            String trangThai = request.getParameter("trangThai");

            if (id == null || id.isEmpty() || ma == null || ma.isEmpty() || ten == null || ten.isEmpty() ||
                    matKhau == null || matKhau.isEmpty() || idCH == null || idCH.isEmpty() || idCV == null || idCV.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                NhanVien nv = new NhanVien();
                nv.setId(Integer.parseInt(id));
                nv.setMa(ma);
                nv.setTen(ten);
                nv.setTenDem(tenDem);
                nv.setHo(ho);
                nv.setGioiTinh(gioiTinh);
                try {
                    nv.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : new Date());
                } catch (Exception e) {
                    nv.setNgaySinh(new Date());
                }
                nv.setDiaChi(diaChi);
                nv.setSdt(sdt);
                nv.setMatKhau(matKhau);
                nv.setIdCH(idCH != null && !idCH.isEmpty() ? Integer.parseInt(idCH) : 0);
                nv.setIdCV(idCV != null && !idCV.isEmpty() ? Integer.parseInt(idCV) : 0);
                nv.setIdGuiBC(idGuiBC != null && !idGuiBC.isEmpty() ? Integer.parseInt(idGuiBC) : 0);
                nv.setTrangThai(trangThai != null && !trangThai.isEmpty() ? Integer.parseInt(trangThai) : 1);
                request.setAttribute("nhanVien", nv);
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
                return;
            }

            try {
                NhanVien nv = new NhanVien();
                nv.setId(Integer.parseInt(id));
                nv.setMa(ma);
                nv.setTen(ten);
                nv.setTenDem(tenDem != null ? tenDem : "");
                nv.setHo(ho != null ? ho : "");
                nv.setGioiTinh(gioiTinh != null ? gioiTinh : "Nam");
                nv.setNgaySinh(ngaySinhStr != null && !ngaySinhStr.isEmpty() ? sdf.parse(ngaySinhStr) : new Date());
                nv.setDiaChi(diaChi != null ? diaChi : "");
                nv.setSdt(sdt != null ? sdt : "");
                nv.setMatKhau(matKhau);
                nv.setIdCH(Integer.parseInt(idCH));
                nv.setIdCV(Integer.parseInt(idCV));
                nv.setIdGuiBC(idGuiBC != null && !idGuiBC.isEmpty() ? Integer.parseInt(idGuiBC) : 0);
                nv.setTrangThai(trangThai != null && !trangThai.isEmpty() ? Integer.parseInt(trangThai) : 1);

                if (dao.update(nv)) {
                    response.sendRedirect("/admin/nhan-vien/hien-thi");
                } else {
                    request.setAttribute("error", "Cập nhật thất bại!");
                    request.setAttribute("nhanVien", nv);
                    List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                    List<ChucVu> chucVuList = chucVuDAO.getAll();
                    request.setAttribute("cuaHangList", cuaHangList);
                    request.setAttribute("chucVuList", chucVuList);
                    request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu!");
                request.setAttribute("nhanVien", dao.getById(Integer.parseInt(id)));
                List<CuaHang> cuaHangList = cuaHangDAO.getAll();
                List<ChucVu> chucVuList = chucVuDAO.getAll();
                request.setAttribute("cuaHangList", cuaHangList);
                request.setAttribute("chucVuList", chucVuList);
                request.getRequestDispatcher("/admin/nhanvien-update.jsp").forward(request, response);
            }
        }
    }
}
