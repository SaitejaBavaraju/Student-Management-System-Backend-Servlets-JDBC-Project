# Student Management System

## Fixed Issue

Clicking **View All Student** was showing an empty page.

## Cause

The problem was in [ListStudentServlet.java](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/java/com/nit/controller/ListStudentServlet.java:23).

- The servlet called `dao.getAllStudents()`.
- If database access failed, the code only printed the exception.
- It did not forward any JSP in the `catch` block.
- Because of that, the browser request finished without visible output.

There was also a second issue in [list_student.jsp](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/webapp/list_student.jsp:1).

- The JSP directly looped over `list`.
- If `list` was null, the page could fail instead of showing a user-friendly message.

## Solution Applied

The bug is fixed with these changes:

1. `ListStudentServlet` now always forwards to `list_student.jsp`.
2. If the database fails, the servlet sends:
   - an empty list
   - an `errorMessage`
3. `list_student.jsp` now:
   - reads `errorMessage`
   - checks if `list` is null or empty
   - shows `No students found.` instead of breaking
4. `StudentDAO` now uses table name `students`, which matches the table created in MySQL.

## Updated Files And Lines

### 1. `ListStudentServlet.java`

File: [ListStudentServlet.java](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/java/com/nit/controller/ListStudentServlet.java:1)

Updated lines:

- Line `5`: added `import java.util.Collections;`
- Lines `23-30`: added safe error handling for DB failure
- Lines `32-33`: always forward request to `list_student.jsp`

### 2. `list_student.jsp`

File: [list_student.jsp](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/webapp/list_student.jsp:1)

Updated lines:

- Lines `2-5`: read `list` and `errorMessage` from request
- Lines `7-13`: added full HTML document structure
- Lines `17-19`: show error message on page
- Lines `30-48`: check `list` before loop and show `No students found.` when empty
- Lines `51-52`: close HTML document

### 3. `StudentDAO.java`

File: [StudentDAO.java](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/java/com/nit/DAO/StudentDAO.java:1)

Updated lines:

- Line `15`: changed `INSERT INTO student` to `INSERT INTO students`
- Line `26`: changed `UPDATE student` to `UPDATE students`
- Line `39`: changed `DELETE FROM student` to `DELETE FROM students`
- Line `49`: changed `SELECT * FROM student` to `SELECT * FROM students`
- Line `65`: changed `SELECT * FROM student WHERE ID=?` to `SELECT * FROM students WHERE ID=?`

## Updated Code Snippets

### 1. Updated `ListStudentServlet.java`

File: [ListStudentServlet.java](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/java/com/nit/controller/ListStudentServlet.java:1)

```java
package com.nit.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collections;

import com.nit.DAO.StudentDAO;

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
                    "Unable to load students. Check the database connection and table configuration.");
            log("Failed to load students", e);
        }

        RequestDispatcher rd = req.getRequestDispatcher("list_student.jsp");
        rd.forward(req, resp);
    }
}
```

### 2. Updated `list_student.jsp`

File: [list_student.jsp](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/webapp/list_student.jsp:1)

```jsp
<%@ page import="java.util.*, com.nit.DTO.Student" %>
<%
List<Student> list = (List<Student>) request.getAttribute("list");
String errorMessage = (String) request.getAttribute("errorMessage");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Students</title>
</head>
<body>

<a href="add_student.jsp">Add New Student</a><br><br>

<% if (errorMessage != null) { %>
<p style="color:red;"><%= errorMessage %></p>
<% } %>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Branch</th>
    <th>Action</th>
</tr>

<% if (list != null && !list.isEmpty()) {
for(Student e : list) {
%>
<tr>
    <td><%=e.getId()%></td>
    <td><%=e.getName()%></td>
    <td><%=e.getEmail()%></td>
    <td><%=e.getBranch()%></td>
    <td>
        <a href="edit?id=<%=e.getId()%>">Edit</a> |
        <a href="delete?id=<%=e.getId()%>">Delete</a>
    </td>
</tr>
<% }
} else { %>
<tr>
    <td colspan="5">No students found.</td>
</tr>
<% } %>
</table>

</body>
</html>
```

### 3. Updated `StudentDAO.java`

File: [StudentDAO.java](/C:/Users/ADMIN/eclipse-workspace-Version-2025-09/StudentManagementSystem_pb/src/main/java/com/nit/DAO/StudentDAO.java:1)

```java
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
	public void addStudent(Student s ) throws ClassNotFoundException, SQLException {
	String query ="INSERT INTO students (NAME,EMAIL,BRANCH) VALUES(?,?,?)";
	Connection con=DBUtil.getConnection();
	PreparedStatement ps=con.prepareStatement(query);
	ps.setString(1, s.getName());
	ps.setString(2, s.getEmail());
	ps.setString(3, s.getBranch());
	int count=ps.executeUpdate();
	System.out.println(count+" row inserted");
	}
	
	public void updateStudent(Student s) throws ClassNotFoundException, SQLException {
		String query="UPDATE students SET NAME=?,EMAIL=?,BRANCH=? WHERE ID=?";
		Connection con=DBUtil.getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, s.getName());
		ps.setString(2, s.getEmail());
		ps.setString(3, s.getBranch());
		ps.setInt(4, s.getId());
		int count=ps.executeUpdate();
		System.out.println(count+" row updated");
		
	}
	
	public void deleteStudent(int id) throws ClassNotFoundException, SQLException {
		String query="DELETE FROM students WHERE ID=?";
		Connection con=DBUtil.getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1, id);
		int count=ps.executeUpdate();
		System.out.println(count+" row deleted");
		
	}
	public List<Student> getAllStudents() throws ClassNotFoundException, SQLException {
		List<Student> students=new ArrayList<>();
		String query="SELECT * FROM students";
		Connection con=DBUtil.getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		ResultSet rs =ps.executeQuery();
		while(rs.next()) {
			Student s=new Student();
			s.setId(rs.getInt("ID"));
			s.setName(rs.getString("NAME"));
			s.setEmail(rs.getString("EMAIL"));
			s.setBranch(rs.getString("BRANCH"));
			students.add(s);
		}
		return students;
		
	}
	public Student getStudentById(int id) throws ClassNotFoundException, SQLException {
		String query="SELECT * FROM students WHERE ID=?";
		Connection con=DBUtil.getConnection();
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1, id);
		ResultSet rs =ps.executeQuery();
		while(rs.next()) {
			 Student s=new Student();
			 s.setId(rs.getInt("ID"));
			 s.setName(rs.getString("NAME"));
			 s.setEmail(rs.getString("EMAIL"));
			 s.setBranch(rs.getString("BRANCH"));
			 return s;
		
		}
		return null;
		
	}
}
```

## Result

Now when **View All Student** is clicked:

- if data loads correctly, the student list is shown
- if database access fails, the page still opens and shows an error message
- if no records exist, the page shows `No students found.`
