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
 * TeacherServlet - Handles teacher operations
 * 
 * This servlet allows teachers to:
 * - View courses assigned to them
 * - Select a course to view enrolled students
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class TeacherServlet extends HttpServlet {
    
    /**
     * Handles GET requests - displays teacher dashboard
     * 
     * @param request HttpServletRequest object
     * @param response HttpServletResponse object
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is logged in and is teacher
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userType") == null || 
            !session.getAttribute("userType").equals("TEACHER")) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            MongoDatabase database = MongoDBUtil.getDatabase();
            User user = (User) session.getAttribute("user");
            ObjectId teacherId = user.getId();
            
            // Get courses assigned to this teacher
            MongoCollection<Document> coursesCollection = database.getCollection("courses");
            List<Course> teacherCourses = new ArrayList<>();
            Document courseQuery = new Document("teacherId", teacherId);
            for (Document doc : coursesCollection.find(courseQuery)) {
                teacherCourses.add(Course.fromDocument(doc));
            }
            
            request.setAttribute("courses", teacherCourses);
            
            // Check if a specific course is selected to view students
            String selectedCourseIdStr = request.getParameter("courseId");
            if (selectedCourseIdStr != null && !selectedCourseIdStr.isEmpty()) {
                ObjectId selectedCourseId = new ObjectId(selectedCourseIdStr);
                
                // Get enrollments for this course
                MongoCollection<Document> enrollmentsCollection = database.getCollection("enrollments");
                List<Enrollment> enrollments = new ArrayList<>();
                Document enrollmentQuery = new Document("courseId", selectedCourseId);
                for (Document doc : enrollmentsCollection.find(enrollmentQuery)) {
                    enrollments.add(Enrollment.fromDocument(doc));
                }
                
                // Get course name
                Document selectedCourseDoc = coursesCollection.find(
                    new Document("_id", selectedCourseId)
                ).first();
                
                if (selectedCourseDoc != null) {
                    Course selectedCourse = Course.fromDocument(selectedCourseDoc);
                    request.setAttribute("selectedCourse", selectedCourse);
                    request.setAttribute("enrollments", enrollments);
                }
            }
            
            request.getRequestDispatcher("/teacher-dashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading dashboard: " + e.getMessage());
            request.getRequestDispatcher("/teacher-dashboard.jsp").forward(request, response);
        }
    }
}
