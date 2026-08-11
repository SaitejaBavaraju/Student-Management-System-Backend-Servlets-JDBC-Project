package com.nit.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
 
import com.nit.DTO.Student;
import com.nit.util.DBUtil;

public class StudentDAO {
	public void addStudent(Student s) throws ClassNotFoundException, SQLException {
		String query = "INSERT INTO students (NAME,EMAIL,BRANCH) VALUES(?,?,?)";
		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(query)) {
			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getBranch());
			int count = ps.executeUpdate();
			System.out.println(count + " row inserted");
		}
	}
	
	public void updateStudent(Student s) throws ClassNotFoundException, SQLException {
		String query = "UPDATE students SET NAME=?,EMAIL=?,BRANCH=? WHERE ID=?";
		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(query)) {
			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getBranch());
			ps.setInt(4, s.getId());
			int count = ps.executeUpdate();
			System.out.println(count + " row updated");
		}
	}
	
	public void deleteStudent(int id) throws ClassNotFoundException, SQLException {
		String query = "DELETE FROM students WHERE ID=?";
		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(query)) {
			ps.setInt(1, id);
			int count = ps.executeUpdate();
			System.out.println(count + " row deleted");
		}
	}

	public List<Student> getAllStudents() throws ClassNotFoundException, SQLException {
		List<Student> students = new ArrayList<>();
		String query = "SELECT * FROM students";
		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Student s = new Student();
				s.setId(rs.getInt("ID"));
				s.setName(rs.getString("NAME"));
				s.setEmail(rs.getString("EMAIL"));
				s.setBranch(rs.getString("BRANCH"));
				students.add(s);
			}
		}
		return students;
	}

	public Student getStudentById(int id) throws ClassNotFoundException, SQLException {
		String query = "SELECT * FROM students WHERE ID=?";
		try (Connection con = DBUtil.getConnection();
				PreparedStatement ps = con.prepareStatement(query)) {
			ps.setInt(1, id);	
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Student s = new Student();
					s.setId(rs.getInt("ID"));
					s.setName(rs.getString("NAME"));
					s.setEmail(rs.getString("EMAIL"));
					s.setBranch(rs.getString("BRANCH"));
					return s;
				}
			}
		}
		return null;
	}
}
