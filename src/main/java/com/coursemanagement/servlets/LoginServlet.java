package com.coursemanagement.servlets;

import com.coursemanagement.models.User;
import com.coursemanagement.utils.MongoDBUtil;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * LoginServlet - Handles user authentication
 * 
 * This servlet processes login requests and manages user sessions.
 * It validates user credentials against the MongoDB database and
 * redirects users to appropriate dashboards based on their role.
 * 
 * Reference: http://javabyprakash.blogspot.com/2015/01/simple-login-demo-using-jsp-servlet-and.html
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class LoginServlet extends HttpServlet {
    
    /**
     * Handles GET requests - displays the login page
     * 
     * @param request HttpServletRequest object
     * @param response HttpServletResponse object
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
    
    /**
     * Handles POST requests - processes login authentication
     * 
     * @param request HttpServletRequest object containing username and password
     * @param response HttpServletResponse object
     * @throws ServletException if servlet error occurs
     * @throws IOException if I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Validate input
        if (username == null || username.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Please enter both username and password");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }
        
        try {
            // Access MongoDB database
            MongoDatabase database = MongoDBUtil.getDatabase();
            MongoCollection<Document> usersCollection = database.getCollection("users");
            
            // Find user by username and password
            Document query = new Document("username", username)
                    .append("password", password);
            Document userDoc = usersCollection.find(query).first();
            
            if (userDoc != null) {
                // User authenticated successfully
                User user = User.fromDocument(userDoc);
                
                // Create session and store user information
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setAttribute("username", user.getUsername());
                session.setAttribute("fullName", user.getFullName());
                session.setAttribute("userType", user.getUserType().toString());
                session.setMaxInactiveInterval(30 * 60); // 30 minutes
                
                // Redirect based on user type
                String userType = user.getUserType().toString();
                switch (userType) {
                    case "ADMIN":
                        response.sendRedirect(request.getContextPath() + "/admin");
                        break;
                    case "TEACHER":
                        response.sendRedirect(request.getContextPath() + "/teacher");
                        break;
                    case "STUDENT":
                        response.sendRedirect(request.getContextPath() + "/student");
                        break;
                    default:
                        request.setAttribute("error", "Invalid user type");
                        request.getRequestDispatcher("/login.jsp").forward(request, response);
                }
            } else {
                // Authentication failed
                request.setAttribute("error", "Invalid username or password");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
