package com.nit.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.nit.DAO.StudentDAO;
import com.nit.DTO.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit")
public class EditStudentServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("id"));
		StudentDAO dao=new StudentDAO();
		try {
			Student s=dao.getStudentById(id);
			request.setAttribute("student", s);
			RequestDispatcher rd= request.getRequestDispatcher("edit_student.jsp");
			rd.forward(request, response);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}

}
