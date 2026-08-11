package com.nit.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.nit.DAO.StudentDAO;
import com.nit.DTO.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class UpdateStudentServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("id"));
		
        String name=request.getParameter("name");
        String email=request.getParameter("email");
        String branch=request.getParameter("branch");
        
        Student s = new Student();
        s.setId(id);
        s.setName(name);
        s.setEmail(email);
        s.setBranch(branch);
         
        StudentDAO dao = new StudentDAO();
        try {
			dao.updateStudent(s);
			response.sendRedirect("list");
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}

}
