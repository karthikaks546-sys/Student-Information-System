<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.college.model.Student" %>
<%@ page import="com.college.util.HtmlUtil" %>
<%
    List<Student> students = (List<Student>) request.getAttribute("students");
    String msg = request.getParameter("msg");
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Student Information System</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
<div class="container">
    <h1>Student Information System</h1>
    <p class="subtitle">Java Servlets + JSP + MySQL (JDBC)</p>

    <% if (msg != null) { %><div class="alert success"><%= HtmlUtil.esc(msg) %></div><% } %>
    <% if (error != null) { %><div class="alert error"><%= HtmlUtil.esc(error) %></div><% } %>

    <div class="toolbar">
        <a class="btn btn-primary" href="<%= request.getContextPath() %>/students?action=new">+ Add New Student</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>Student ID</th>
            <th>Name</th>
            <th>USN</th>
            <th>Email</th>
            <th>Branch</th>
            <th>Semester</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <% if (students == null || students.isEmpty()) { %>
        <tr><td colspan="7" class="empty">No student records found.</td></tr>
        <% } else {
               for (Student s : students) { %>
        <tr>
            <td><%= s.getStudentId() %></td>
            <td><%= HtmlUtil.esc(s.getName()) %></td>
            <td><%= HtmlUtil.esc(s.getUsn()) %></td>
            <td><%= HtmlUtil.esc(s.getEmail()) %></td>
            <td><%= HtmlUtil.esc(s.getBranch()) %></td>
            <td><%= s.getSemester() %></td>
            <td>
                <a class="btn btn-edit" href="<%= request.getContextPath() %>/students?action=edit&id=<%= s.getStudentId() %>">Edit</a>
                <a class="btn btn-delete"
                   href="<%= request.getContextPath() %>/students?action=delete&id=<%= s.getStudentId() %>"
                   onclick="return confirm('Delete this student?');">Delete</a>
            </td>
        </tr>
        <%   }
           } %>
        </tbody>
    </table>
</div>
</body>
</html>
