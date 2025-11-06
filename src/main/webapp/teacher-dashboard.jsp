<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.coursemanagement.models.Course" %>
<%@ page import="com.coursemanagement.models.Enrollment" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Teacher Dashboard - Course Management System</title>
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
        .course-item {
            transition: all 0.2s;
        }
        .course-item:hover {
            background-color: #e9ecef;
        }
    </style>
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar navbar-dark">
        <div class="container-fluid">
            <span class="navbar-brand mb-0 h1">
                <i class="bi bi-person-workspace"></i> Teacher Dashboard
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
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger alert-dismissible fade show">
                <i class="bi bi-exclamation-triangle"></i> <%= request.getAttribute("error") %>
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        <% } %>

        <div class="row">
            <!-- My Courses -->
            <div class="col-md-4">
                <div class="card">
                    <div class="card-header">
                        <i class="bi bi-book"></i> My Courses
                    </div>
                    <div class="card-body">
                        <% 
                            List<Course> courses = (List<Course>) request.getAttribute("courses");
                            if (courses != null && !courses.isEmpty()) {
                        %>
                            <div class="list-group">
                                <% for (Course course : courses) { %>
                                    <a href="<%= request.getContextPath() %>/teacher?courseId=<%= course.getId().toString() %>" 
                                       class="list-group-item list-group-item-action course-item">
                                        <div class="d-flex w-100 justify-content-between">
                                            <h6 class="mb-1"><%= course.getCourseName() %></h6>
                                            <small><i class="bi bi-chevron-right"></i></small>
                                        </div>
                                        <small class="text-muted"><%= course.getCourseCode() %></small>
                                    </a>
                                <% } %>
                            </div>
                        <% } else { %>
                            <div class="text-center text-muted py-4">
                                <i class="bi bi-inbox" style="font-size: 3rem;"></i>
                                <p class="mt-2">No courses assigned</p>
                            </div>
                        <% } %>
                    </div>
                </div>
            </div>

            <!-- Enrolled Students -->
            <div class="col-md-8">
                <% 
                    Course selectedCourse = (Course) request.getAttribute("selectedCourse");
                    if (selectedCourse != null) {
                %>
                    <div class="card">
                        <div class="card-header">
                            <i class="bi bi-people"></i> Enrolled Students - <%= selectedCourse.getCourseName() %>
                            <span class="badge bg-primary"><%= selectedCourse.getCourseCode() %></span>
                        </div>
                        <div class="card-body">
                            <% 
                                List<Enrollment> enrollments = (List<Enrollment>) request.getAttribute("enrollments");
                                if (enrollments != null && !enrollments.isEmpty()) {
                            %>
                                <div class="table-responsive">
                                    <table class="table table-hover">
                                        <thead>
                                            <tr>
                                                <th>#</th>
                                                <th>Student Name</th>
                                                <th>Enrollment Date</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <% 
                                                int count = 1;
                                                for (Enrollment enrollment : enrollments) { 
                                            %>
                                                <tr>
                                                    <td><%= count++ %></td>
                                                    <td>
                                                        <i class="bi bi-person-badge"></i> 
                                                        <%= enrollment.getStudentName() %>
                                                    </td>
                                                    <td>
                                                        <%= new java.text.SimpleDateFormat("MMM dd, yyyy").format(enrollment.getEnrollmentDate()) %>
                                                    </td>
                                                </tr>
                                            <% } %>
                                        </tbody>
                                    </table>
                                </div>
                                <div class="mt-3">
                                    <small class="text-muted">
                                        <i class="bi bi-info-circle"></i> 
                                        Total Students: <strong><%= enrollments.size() %></strong>
                                    </small>
                                </div>
                            <% } else { %>
                                <div class="text-center text-muted py-4">
                                    <i class="bi bi-inbox" style="font-size: 3rem;"></i>
                                    <p class="mt-2">No students enrolled in this course yet</p>
                                </div>
                            <% } %>
                        </div>
                    </div>
                <% } else { %>
                    <div class="card">
                        <div class="card-body text-center py-5">
                            <i class="bi bi-hand-index" style="font-size: 4rem; color: #667eea;"></i>
                            <h5 class="mt-3">Select a course to view enrolled students</h5>
                            <p class="text-muted">Click on a course from the left panel</p>
                        </div>
                    </div>
                <% } %>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
