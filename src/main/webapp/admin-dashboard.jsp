<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.coursemanagement.models.Course" %>
<%@ page import="com.coursemanagement.models.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - Course Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .navbar {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        }
        .card {
            border: none;
            border-radius: 10px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.08);
            margin-bottom: 20px;
        }
        .card-header {
            background-color: #f8f9fa;
            border-bottom: 2px solid #667eea;
            font-weight: 600;
        }
        .table-hover tbody tr:hover {
            background-color: #f1f3f5;
        }
    </style>
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar navbar-dark">
        <div class="container-fluid">
            <span class="navbar-brand mb-0 h1">
                <i class="bi bi-shield-check"></i> Admin Dashboard
            </span>
            <div class="text-white">
                <i class="bi bi-person-circle"></i> <%= session.getAttribute("fullName") %>
                <a href="<%= request.getContextPath() %>/logout" class="btn btn-outline-light btn-sm ms-3">
                    <i class="bi bi-box-arrow-right"></i> Logout
                </a>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <% if (request.getAttribute("success") != null) { %>
            <div class="alert alert-success alert-dismissible fade show">
                <i class="bi bi-check-circle"></i> <%= request.getAttribute("success") %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        <% } %>
        
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger alert-dismissible fade show">
                <i class="bi bi-exclamation-triangle"></i> <%= request.getAttribute("error") %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        <% } %>

        <!-- Add Course Form -->
        <div class="card">
            <div class="card-header">
                <i class="bi bi-plus-circle"></i> Add New Course
            </div>
            <div class="card-body">
                <form method="post" action="<%= request.getContextPath() %>/admin">
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="courseName" class="form-label">Course Name</label>
                            <input type="text" class="form-control" id="courseName" name="courseName" required>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label for="courseCode" class="form-label">Course Code</label>
                            <input type="text" class="form-control" id="courseCode" name="courseCode" required>
                        </div>
                    </div>
                    <div class="mb-3">
                        <label for="description" class="form-label">Description</label>
                        <textarea class="form-control" id="description" name="description" rows="2"></textarea>
                    </div>
                    <div class="mb-3">
                        <label for="teacherId" class="form-label">Assign Teacher</label>
                        <select class="form-select" id="teacherId" name="teacherId" required>
                            <option value="">Select a teacher...</option>
                            <% 
                                List<User> teachers = (List<User>) request.getAttribute("teachers");
                                if (teachers != null) {
                                    for (User teacher : teachers) {
                            %>
                                <option value="<%= teacher.getId().toString() %>">
                                    <%= teacher.getFullName() %> (<%= teacher.getUsername() %>)
                                </option>
                            <%
                                    }
                                }
                            %>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-plus-lg"></i> Add Course
                    </button>
                </form>
            </div>
        </div>

        <!-- All Courses Table -->
        <div class="card">
            <div class="card-header">
                <i class="bi bi-list-ul"></i> All Courses
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover">
                        <thead>
                            <tr>
                                <th>Course Code</th>
                                <th>Course Name</th>
                                <th>Description</th>
                                <th>Assigned Teacher</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% 
                                List<Course> courses = (List<Course>) request.getAttribute("courses");
                                if (courses != null && !courses.isEmpty()) {
                                    for (Course course : courses) {
                            %>
                                <tr>
                                    <td><span class="badge bg-primary"><%= course.getCourseCode() %></span></td>
                                    <td><strong><%= course.getCourseName() %></strong></td>
                                    <td><%= course.getDescription() != null ? course.getDescription() : "N/A" %></td>
                                    <td><i class="bi bi-person"></i> <%= course.getTeacherName() %></td>
                                </tr>
                            <%
                                    }
                                } else {
                            %>
                                <tr>
                                    <td colspan="4" class="text-center text-muted">No courses available</td>
                                </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
