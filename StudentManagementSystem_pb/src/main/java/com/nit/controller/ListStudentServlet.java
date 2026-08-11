package com.nit.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collections;

import com.nit.DAO.StudentDAO;
import com.nit.util.DBUtil;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/list")
public class ListStudentServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        StudentDAO dao = new StudentDAO();
        try {
            req.setAttribute("list", dao.getAllStudents());
        } catch (ClassNotFoundException | SQLException e) {
            req.setAttribute("list", Collections.emptyList());
            req.setAttribute("errorMessage",
                    "Unable to load students from " + DBUtil.getConnectionInfo() + ". " + e.getMessage());
            log("Failed to load students", e);
        }

        RequestDispatcher rd = req.getRequestDispatcher("list_student.jsp");
        rd.forward(req, resp);
		
    }
}
