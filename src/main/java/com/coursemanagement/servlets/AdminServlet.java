package com.coursemanagement.servlets;

import com.coursemanagement.models.Course;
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
 * AdminServlet - Handles admin operations
 * 
 * This servlet allows administrators to:
 * - View all courses
 * - Add new courses
 * - Assign teachers to courses
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class AdminServlet extends HttpServlet {
    
    /**
     * Handles GET requests - displays admin dashboard
     * 
     * @param request HttpServletRequest object
     * @param response HttpServletResponse object
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is logged in and is admin
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userType") == null || 
            !session.getAttribute("userType").equals("ADMIN")) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            MongoDatabase database = MongoDBUtil.getDatabase();
            
            // Get all courses
            MongoCollection<Document> coursesCollection = database.getCollection("courses");
            List<Course> courses = new ArrayList<>();
            for (Document doc : coursesCollection.find()) {
                courses.add(Course.fromDocument(doc));
            }
            
            // Get all teachers
            MongoCollection<Document> usersCollection = database.getCollection("users");
            List<User> teachers = new ArrayList<>();
            Document teacherQuery = new Document("userType", "TEACHER");
            for (Document doc : usersCollection.find(teacherQuery)) {
                teachers.add(User.fromDocument(doc));
            }
            
            request.setAttribute("courses", courses);
            request.setAttribute("teachers", teachers);
            request.getRequestDispatcher("/admin-dashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading dashboard: " + e.getMessage());
            request.getRequestDispatcher("/admin-dashboard.jsp").forward(request, response);
        }
    }
    
    /**
     * Handles POST requests - adds a new course
     * 
     * @param request HttpServletRequest object
     * @param response HttpServletResponse object
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is logged in and is admin
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userType") == null || 
            !session.getAttribute("userType").equals("ADMIN")) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String courseName = request.getParameter("courseName");
        String courseCode = request.getParameter("courseCode");
        String description = request.getParameter("description");
        String teacherIdStr = request.getParameter("teacherId");
        
        // Validate input
        if (courseName == null || courseName.trim().isEmpty() || 
            courseCode == null || courseCode.trim().isEmpty() ||
            teacherIdStr == null || teacherIdStr.trim().isEmpty()) {
            request.setAttribute("error", "All fields are required");
            doGet(request, response);
            return;
        }
        
        try {
            MongoDatabase database = MongoDBUtil.getDatabase();
            
            // Get teacher information
            MongoCollection<Document> usersCollection = database.getCollection("users");
            ObjectId teacherId = new ObjectId(teacherIdStr);
            Document teacherDoc = usersCollection.find(new Document("_id", teacherId)).first();
            
            if (teacherDoc == null) {
                request.setAttribute("error", "Teacher not found");
                doGet(request, response);
                return;
            }
            
            String teacherName = teacherDoc.getString("fullName");
            
            // Create new course
            Course course = new Course(courseName, courseCode, description, teacherId, teacherName);
            
            // Insert into database
            MongoCollection<Document> coursesCollection = database.getCollection("courses");
            coursesCollection.insertOne(course.toDocument());
            
            request.setAttribute("success", "Course added successfully!");
            doGet(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error adding course: " + e.getMessage());
            doGet(request, response);
        }
    }
}
