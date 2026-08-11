<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ page import="com.nit.DTO.Student" %>
<%
Student s = (Student) request.getAttribute("student");
%>

<form action="update" method="post">
    <input type="hidden" name="id" value="<%=s.getId()%>">

    Name: <input type="text" name="name" value="<%=s.getName()%>"><br>
    Email: <input type="text" name="email" value="<%=s.getEmail()%>"><br>
    Branch: <input type="text" name="branch" value="<%=s.getBranch()%>"><br>

    <button type="submit">Update</button>
</form>
</body>
</html>