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
<body style="text-align: center;">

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
