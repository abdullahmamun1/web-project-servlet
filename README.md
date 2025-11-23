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

This project fulfills all requirements:

- **R-1**: ✅ Three user types (Admin, Teacher, Student)
- **R-2**: ✅ Username/password authentication
- **R-3**: ✅ Admin can add courses and assign teachers
- **R-4**: ✅ Students can register for and view courses
- **R-5**: ✅ Teachers can view courses and student lists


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
