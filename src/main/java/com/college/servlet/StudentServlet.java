package com.college.servlet;

import com.college.dao.StudentDAO;
import com.college.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller servlet. One servlet handles every action using the "action" parameter:
 *   GET  /students              -> list all students
 *   GET  /students?action=new   -> show empty form
 *   GET  /students?action=edit&id=1   -> show form filled with student 1
 *   GET  /students?action=delete&id=1 -> delete student 1
 *   POST /students (action=insert | update) -> save form data
 */
@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    request.getRequestDispatcher("/student-form.jsp").forward(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "delete":
                    deleteStudent(request, response);
                    break;
                default:
                    listStudents(request, response);
            }
        } catch (SQLException e) {
            showError(request, response, "Database error: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        try {
            Student s = readStudentFromForm(request);
            if ("update".equals(action)) {
                dao.updateStudent(s);
                redirectWithMessage(response, request, "Student updated successfully!");
            } else {
                dao.addStudent(s);
                redirectWithMessage(response, request, "Student added successfully!");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Student ID and Semester must be numbers.");
            forwardBackToForm(request, response, action);
        } catch (SQLException e) {
            // error code 1062 = duplicate entry (Student ID or USN already exists)
            if (e.getErrorCode() == 1062) {
                request.setAttribute("error", "Student ID or USN already exists. Please use a different one.");
            } else {
                request.setAttribute("error", "Database error: " + e.getMessage());
            }
            forwardBackToForm(request, response, action);
        }
    }

    // ---------- helper methods ----------

    private void listStudents(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<Student> students = dao.getAllStudents();
        request.setAttribute("students", students);
        request.getRequestDispatcher("/student-list.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Student student = dao.getStudentById(id);
        if (student == null) {
            redirectWithMessage(response, request, "Student not found.");
            return;
        }
        request.setAttribute("student", student);
        request.setAttribute("isEdit", true);
        request.getRequestDispatcher("/student-form.jsp").forward(request, response);
    }

    private void deleteStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        dao.deleteStudent(id);
        redirectWithMessage(response, request, "Student deleted successfully!");
    }

    private Student readStudentFromForm(HttpServletRequest request) {
        Student s = new Student();
        s.setStudentId(Integer.parseInt(request.getParameter("studentId").trim()));
        s.setName(request.getParameter("name").trim());
        s.setUsn(request.getParameter("usn").trim().toUpperCase());
        s.setEmail(request.getParameter("email").trim());
        s.setBranch(request.getParameter("branch"));
        s.setSemester(Integer.parseInt(request.getParameter("semester")));
        return s;
    }

    // After a successful change, redirect to the list page (prevents duplicate submit on refresh)
    private void redirectWithMessage(HttpServletResponse response, HttpServletRequest request, String msg)
            throws IOException {
        response.sendRedirect(request.getContextPath() + "/students?msg=" + URLEncoder.encode(msg, "UTF-8"));
    }

    // When validation/DB fails, show the form again with the typed values and an error message
    private void forwardBackToForm(HttpServletRequest request, HttpServletResponse response, String action)
            throws ServletException, IOException {
        Student s = new Student();
        s.setName(request.getParameter("name"));
        s.setUsn(request.getParameter("usn"));
        s.setEmail(request.getParameter("email"));
        s.setBranch(request.getParameter("branch"));
        try {
            s.setStudentId(Integer.parseInt(request.getParameter("studentId").trim()));
            s.setSemester(Integer.parseInt(request.getParameter("semester")));
        } catch (Exception ignored) { }
        request.setAttribute("student", s);
        request.setAttribute("isEdit", "update".equals(action));
        request.getRequestDispatcher("/student-form.jsp").forward(request, response);
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        request.setAttribute("error", message);
        request.setAttribute("students", new java.util.ArrayList<Student>());
        request.getRequestDispatcher("/student-list.jsp").forward(request, response);
    }
}
