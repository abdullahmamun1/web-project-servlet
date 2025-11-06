package com.coursemanagement.servlets;

import com.coursemanagement.models.Course;
import com.coursemanagement.models.Enrollment;
import com.coursemanagement.models.User;
import com.coursemanagement.utils.MongoDBUtil;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentServlet - Handles student operations
 * 
 * This servlet allows students to:
 * - View available courses
 * - Register for new courses
 * - View their enrolled courses
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class StudentServlet extends HttpServlet {
    
    /**
     * Handles GET requests - displays student dashboard
     * 
     * @param request HttpServletRequest object
     * @param response HttpServletResponse object
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is logged in and is student
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userType") == null || 
            !session.getAttribute("userType").equals("STUDENT")) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            MongoDatabase database = MongoDBUtil.getDatabase();
            User user = (User) session.getAttribute("user");
            ObjectId studentId = user.getId();
            
            // Get all available courses
            MongoCollection<Document> coursesCollection = database.getCollection("courses");
            List<Course> allCourses = new ArrayList<>();
            for (Document doc : coursesCollection.find()) {
                allCourses.add(Course.fromDocument(doc));
            }
            
            // Get student's enrolled courses
            MongoCollection<Document> enrollmentsCollection = database.getCollection("enrollments");
            List<Enrollment> enrollments = new ArrayList<>();
            Document enrollmentQuery = new Document("studentId", studentId);
            for (Document doc : enrollmentsCollection.find(enrollmentQuery)) {
                enrollments.add(Enrollment.fromDocument(doc));
            }
            
            // Filter out courses already enrolled
            List<ObjectId> enrolledCourseIds = new ArrayList<>();
            for (Enrollment e : enrollments) {
                enrolledCourseIds.add(e.getCourseId());
            }
            
            List<Course> availableCourses = new ArrayList<>();
            for (Course course : allCourses) {
                if (!enrolledCourseIds.contains(course.getId())) {
                    availableCourses.add(course);
                }
            }
            
            request.setAttribute("availableCourses", availableCourses);
            request.setAttribute("enrolledCourses", enrollments);
            request.getRequestDispatcher("/student-dashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading dashboard: " + e.getMessage());
            request.getRequestDispatcher("/student-dashboard.jsp").forward(request, response);
        }
    }
    
    /**
     * Handles POST requests - enrolls student in a course
     * 
     * @param request HttpServletRequest object
     * @param response HttpServletResponse object
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is logged in and is student
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userType") == null || 
            !session.getAttribute("userType").equals("STUDENT")) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String courseIdStr = request.getParameter("courseId");
        
        if (courseIdStr == null || courseIdStr.trim().isEmpty()) {
            request.setAttribute("error", "Course ID is required");
            doGet(request, response);
            return;
        }
        
        try {
            MongoDatabase database = MongoDBUtil.getDatabase();
            User user = (User) session.getAttribute("user");
            ObjectId studentId = user.getId();
            ObjectId courseId = new ObjectId(courseIdStr);
            
            // Check if already enrolled
            MongoCollection<Document> enrollmentsCollection = database.getCollection("enrollments");
            Document existingEnrollment = enrollmentsCollection.find(
                new Document("studentId", studentId).append("courseId", courseId)
            ).first();
            
            if (existingEnrollment != null) {
                request.setAttribute("error", "You are already enrolled in this course");
                doGet(request, response);
                return;
            }
            
            // Get course information
            MongoCollection<Document> coursesCollection = database.getCollection("courses");
            Document courseDoc = coursesCollection.find(new Document("_id", courseId)).first();
            
            if (courseDoc == null) {
                request.setAttribute("error", "Course not found");
                doGet(request, response);
                return;
            }
            
            Course course = Course.fromDocument(courseDoc);
            
            // Create enrollment
            Enrollment enrollment = new Enrollment(
                studentId, 
                user.getFullName(), 
                courseId, 
                course.getCourseName(), 
                course.getCourseCode()
            );
            
            enrollmentsCollection.insertOne(enrollment.toDocument());
            
            request.setAttribute("success", "Successfully enrolled in " + course.getCourseName());
            doGet(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error enrolling in course: " + e.getMessage());
            doGet(request, response);
        }
    }
}
