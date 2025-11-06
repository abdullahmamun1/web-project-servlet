# Course Management System

A complete Java Servlet and JSP-based web application for managing online courses with MongoDB integration.

## Overview

This web application provides a course management system with three distinct user roles:
- **Admin**: Manage courses and assign teachers
- **Teacher**: View assigned courses and student enrollments
- **Student**: Register for courses and view enrolled courses

## Features

- ✅ User authentication with username/password
- ✅ Role-based access control (Admin, Teacher, Student)
- ✅ Admin dashboard for course management
- ✅ Teacher dashboard for viewing courses and student lists
- ✅ Student dashboard for course registration
- ✅ Modern, responsive Bootstrap UI
- ✅ MongoDB NoSQL database integration
- ✅ Session management for secure access

## Technology Stack

- **Backend**: Java Servlets 4.0, JSP 2.3
- **Frontend**: Bootstrap 5, HTML5, CSS3
- **Database**: MongoDB (NoSQL)
- **Server**: Apache Tomcat 7 (Embedded)
- **Build Tool**: Apache Maven

## Prerequisites

- Java JDK 11 or higher
- Maven 3.x
- MongoDB 4.x or higher (local or cloud instance)

## MongoDB Setup

### Option 1: Local MongoDB Installation

1. Download and install MongoDB from https://www.mongodb.com/try/download/community
2. Start MongoDB service:
   ```bash
   mongod
   ```
3. The application will connect to `mongodb://localhost:27017` by default

### Option 2: MongoDB Atlas (Cloud)

1. Create a free account at https://www.mongodb.com/cloud/atlas
2. Create a cluster and get your connection string
3. Update the connection string in `src/main/java/com/coursemanagement/utils/MongoDBUtil.java`

### Initialize Database with Sample Data

Run the MongoDB initialization script to create sample users and courses:

```bash
# If using local MongoDB
mongo < init-database.js

# Or copy/paste the contents into MongoDB shell
mongo
> use course_management_db
> // Paste contents from init-database.js
```

## Running the Application

1. **Build the project:**
   ```bash
   mvn clean package
   ```

2. **Run the application:**
   ```bash
   mvn tomcat7:run
   ```

3. **Access the application:**
   Open your browser and navigate to http://localhost:5000

## Default Login Credentials

After initializing the database, use these credentials to test the application:

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| Teacher | teacher1 | teacher123 |
| Student | student1 | student123 |

## Project Structure

```
course-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/coursemanagement/
│   │   │   ├── servlets/        # Servlet controllers
│   │   │   │   ├── LoginServlet.java
│   │   │   │   ├── LogoutServlet.java
│   │   │   │   ├── AdminServlet.java
│   │   │   │   ├── TeacherServlet.java
│   │   │   │   └── StudentServlet.java
│   │   │   ├── models/          # Data models
│   │   │   │   ├── User.java
│   │   │   │   ├── Course.java
│   │   │   │   └── Enrollment.java
│   │   │   └── utils/           # Utility classes
│   │   │       └── MongoDBUtil.java
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml      # Servlet mappings
│   │       ├── login.jsp
│   │       ├── admin-dashboard.jsp
│   │       ├── teacher-dashboard.jsp
│   │       └── student-dashboard.jsp
├── init-database.js             # MongoDB initialization script
├── pom.xml                      # Maven configuration
└── README.md
```

## Requirements Fulfillment

This project fulfills all requirements from CSE-446 Web Engineering Lab 3:

- **R-1**: ✅ Three user types (Admin, Teacher, Student)
- **R-2**: ✅ Username/password authentication
- **R-3**: ✅ Admin can add courses and assign teachers
- **R-4**: ✅ Students can register for and view courses
- **R-5**: ✅ Teachers can view courses and student lists

## Code Documentation

All code files include comprehensive documentation following best practices:
- JavaDoc comments for classes and methods
- Inline comments explaining complex logic
- References to external resources used

## Security Notice

⚠️ **EDUCATIONAL PROJECT NOTICE**: This project is designed for educational purposes to demonstrate Servlet/JSP and MongoDB integration concepts. The current implementation uses **plaintext password storage** for simplicity and ease of testing.

**For Production Use:**
- The codebase includes `PasswordUtil.java` with SHA-256 password hashing
- Implement proper password hashing before deploying to production
- Use industry-standard libraries like BCrypt or PBKDF2
- Enable HTTPS for secure data transmission
- Implement CSRF protection and input validation

This project fulfills all CSE-446 lab requirements (R-1 through R-5) and demonstrates:
- MVC architecture with Servlets and JSP
- MongoDB NoSQL database integration
- Session management and role-based access control
- Bootstrap responsive UI design
- Proper code documentation

## Troubleshooting

### MongoDB Connection Issues

If you see "Error connecting to MongoDB":
1. Ensure MongoDB is running
2. Check the connection string in `MongoDBUtil.java`
3. Verify network connectivity

### Port Already in Use

If port 5000 is already in use:
1. Stop the application running on that port
2. Or change the port in `pom.xml` (tomcat7-maven-plugin configuration)

### Build Failures

If Maven build fails:
1. Ensure Java JDK 11 or higher is installed
2. Run `mvn clean` before building
3. Check internet connectivity for dependency downloads

## Development

To modify the database connection:
- Edit `src/main/java/com/coursemanagement/utils/MongoDBUtil.java`
- Update `CONNECTION_STRING` and `DATABASE_NAME` constants

To add new servlets:
1. Create servlet class in `src/main/java/com/coursemanagement/servlets/`
2. Add servlet mapping in `src/main/webapp/WEB-INF/web.xml`
3. Create corresponding JSP page in `src/main/webapp/`

## References

- [Servlet Documentation](https://javapapers.com/servlet/what-is-servlet-mapping/)
- [MongoDB Java Driver](https://www.journaldev.com/4011/mongodb-java-servlet-web-application-example-tutorial)
- [JSP & Bootstrap](http://javabyprakash.blogspot.com/2015/01/simple-login-demo-using-jsp-servlet-and.html)
- [Code Documentation](https://medium.com/@andrewgoldis/how-to-document-source-code-responsibly-2b2f303aa525)

## License

This project is developed for educational purposes as part of CSE-446 Web Engineering Lab.

## Authors

Course Management System Team - 2025
