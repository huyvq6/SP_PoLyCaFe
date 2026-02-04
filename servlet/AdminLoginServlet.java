//package com.example.polyshop.servlet;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//
//import java.io.IOException;
//
//@WebServlet("/admin/login")
//public class AdminLoginServlet extends HttpServlet {
//    private NhanVienDAO dao = new NhanVienDAO();
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.getRequestDispatcher("/admin/login.jsp").forward(req, resp);
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        String ma = req.getParameter("ma");
//        String matKhau = req.getParameter("matKhau");
//        NhanVien nv = dao.selectByMaAndPass(ma, matKhau);
//        if (nv != null && nv.getIdCV() == 1) { // Giả định IdCV=1 là Quản Lý
//            HttpSession session = req.getSession();
//            session.setAttribute("admin", nv);
//            resp.sendRedirect("/admin/dashboard.jsp");
//        } else {
//            req.setAttribute("error", "Sai thông tin hoặc không phải quản lý");
//            req.getRequestDispatcher("/admin/login.jsp").forward(req, resp);
//        }
//    }
//}
