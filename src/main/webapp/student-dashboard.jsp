<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.coursemanagement.models.Course" %>
<%@ page import="com.coursemanagement.models.Enrollment" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Dashboard - Course Management System</title>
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
        .course-card {
            transition: transform 0.2s;
        }
        .course-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 25px rgba(0,0,0,0.15);
        }
    </style>
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar navbar-dark">
        <div class="container-fluid">
            <span class="navbar-brand mb-0 h1">
                <i class="bi bi-mortarboard"></i> Student Dashboard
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

        <!-- Enrolled Courses -->
        <div class="card">
            <div class="card-header">
                <i class="bi bi-check2-square"></i> My Enrolled Courses
            </div>
            <div class="card-body">
                <% 
                    List<Enrollment> enrolledCourses = (List<Enrollment>) request.getAttribute("enrolledCourses");
                    if (enrolledCourses != null && !enrolledCourses.isEmpty()) {
                %>
                    <div class="row">
                        <% for (Enrollment enrollment : enrolledCourses) { %>
                            <div class="col-md-6 mb-3">
                                <div class="card course-card">
                                    <div class="card-body">
                                        <h5 class="card-title">
                                            <span class="badge bg-success me-2"><%= enrollment.getCourseCode() %></span>
                                            <%= enrollment.getCourseName() %>
                                        </h5>
                                        <p class="card-text text-muted">
                                            <i class="bi bi-calendar-check"></i> 
                                            Enrolled: <%= new java.text.SimpleDateFormat("MMM dd, yyyy").format(enrollment.getEnrollmentDate()) %>
                                        </p>
                                    </div>
                                </div>
                            </div>
                        <% } %>
                    </div>
                <% } else { %>
                    <div class="text-center text-muted py-4">
                        <i class="bi bi-inbox" style="font-size: 3rem;"></i>
                        <p class="mt-2">You are not enrolled in any courses yet</p>
                    </div>
                <% } %>
            </div>
        </div>

        <!-- Available Courses -->
        <div class="card">
            <div class="card-header">
                <i class="bi bi-card-list"></i> Available Courses
            </div>
            <div class="card-body">
                <% 
                    List<Course> availableCourses = (List<Course>) request.getAttribute("availableCourses");
                    if (availableCourses != null && !availableCourses.isEmpty()) {
                %>
                    <div class="row">
                        <% for (Course course : availableCourses) { %>
                            <div class="col-md-6 mb-3">
                                <div class="card course-card">
                                    <div class="card-body">
                                        <h5 class="card-title">
                                            <span class="badge bg-primary me-2"><%= course.getCourseCode() %></span>
                                            <%= course.getCourseName() %>
                                        </h5>
                                        <p class="card-text"><%= course.getDescription() != null ? course.getDescription() : "" %></p>
                                        <p class="card-text">
                                            <i class="bi bi-person"></i> <strong>Teacher:</strong> <%= course.getTeacherName() %>
                                        </p>
                                        <form method="post" action="<%= request.getContextPath() %>/student" class="d-inline">
                                            <input type="hidden" name="courseId" value="<%= course.getId().toString() %>">
                                            <button type="submit" class="btn btn-primary btn-sm">
                                                <i class="bi bi-plus-circle"></i> Enroll
                                            </button>
                                        </form>
                                    </div>
                                </div>
                            </div>
                        <% } %>
                    </div>
                <% } else { %>
                    <div class="text-center text-muted py-4">
                        <i class="bi bi-inbox" style="font-size: 3rem;"></i>
                        <p class="mt-2">No courses available for enrollment</p>
                    </div>
                <% } %>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
