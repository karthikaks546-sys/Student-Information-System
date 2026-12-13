<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.college.model.Student" %>
<%@ page import="com.college.util.HtmlUtil" %>
<%
    Student student = (Student) request.getAttribute("student");
    boolean isEdit = Boolean.TRUE.equals(request.getAttribute("isEdit"));
    String error = (String) request.getAttribute("error");

    // Values used to pre-fill the form (empty when adding a new student)
    String id       = (student != null && (isEdit || student.getStudentId() != 0)) ? String.valueOf(student.getStudentId()) : "";
    String name     = (student != null) ? HtmlUtil.esc(student.getName())  : "";
    String usn      = (student != null) ? HtmlUtil.esc(student.getUsn())   : "";
    String email    = (student != null) ? HtmlUtil.esc(student.getEmail()) : "";
    String branch   = (student != null && student.getBranch() != null) ? student.getBranch() : "";
    int semester    = (student != null) ? student.getSemester() : 0;
    String[] branches = {"CSE", "ISE", "ECE", "EEE", "ME", "CE", "Chemistry", "AI & ML"};
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><%= isEdit ? "Update" : "Add" %> Student</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
<div class="container narrow">
    <h1><%= isEdit ? "Update Student" : "Student Registration" %></h1>

    <% if (error != null) { %><div class="alert error"><%= HtmlUtil.esc(error) %></div><% } %>

    <form action="<%= request.getContextPath() %>/students" method="post">
        <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">

        <label for="studentId">Student ID</label>
        <input type="number" id="studentId" name="studentId" value="<%= id %>" min="1" required <%= isEdit ? "readonly" : "" %>>

        <label for="name">Name</label>
        <input type="text" id="name" name="name" value="<%= name %>" maxlength="100" required>

        <label for="usn">USN</label>
        <input type="text" id="usn" name="usn" value="<%= usn %>" maxlength="20" placeholder="e.g. 1DS24CS001" required>

        <label for="email">Email</label>
        <input type="email" id="email" name="email" value="<%= email %>" maxlength="100" required>

        <label for="branch">Branch</label>
        <select id="branch" name="branch" required>
            <option value="">-- Select Branch --</option>
            <% for (String b : branches) { %>
            <option value="<%= b %>" <%= b.equals(branch) ? "selected" : "" %>><%= b %></option>
            <% } %>
        </select>

        <label for="semester">Semester</label>
        <select id="semester" name="semester" required>
            <option value="">-- Select Semester --</option>
            <% for (int i = 1; i <= 8; i++) { %>
            <option value="<%= i %>" <%= (i == semester) ? "selected" : "" %>><%= i %></option>
            <% } %>
        </select>

        <div class="form-actions">
            <button type="submit" class="btn btn-primary"><%= isEdit ? "Update" : "Register" %></button>
            <a class="btn btn-cancel" href="<%= request.getContextPath() %>/students">Cancel</a>
        </div>
    </form>
</div>
</body>
</html>
