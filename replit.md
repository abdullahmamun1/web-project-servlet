# Course Management System

## Overview
A Java Servlet and JSP-based online course management system with MongoDB integration. This project fulfills the requirements of CSE-446 Web Engineering Lab 3.

## Purpose
This web application simulates an online course management system with three user roles:
- **Admin**: Manages courses and assigns teachers
- **Teacher**: Views assigned courses and student enrollments
- **Student**: Registers for courses and views enrolled courses

## Current State
Project implementation in progress. Building a complete Servlet/JSP application with MongoDB backend.

## Recent Changes
- **2025-11-06**: Initial project setup with Maven configuration
- **2025-11-06**: Added MongoDB driver dependencies

## Project Architecture

### Technology Stack
- **Backend**: Java Servlets (javax.servlet 4.0.1)
- **Frontend**: JSP with Bootstrap 5
- **Database**: MongoDB (NoSQL)
- **Server**: Apache Tomcat
- **Build Tool**: Maven

### Project Structure
```
src/
├── main/
│   ├── java/com/coursemanagement/
│   │   ├── servlets/     # Servlet controllers
│   │   ├── models/       # Data models
│   │   └── utils/        # Utility classes (DB connection)
│   └── webapp/
│       ├── WEB-INF/
│       │   └── web.xml   # Servlet mappings
│       ├── css/          # Custom styles
│       └── *.jsp         # JSP view pages
```

### Database Schema (MongoDB Collections)
- **users**: Stores user credentials and roles
- **courses**: Stores course information and teacher assignments
- **enrollments**: Stores student-course relationships

## Lab Requirements Fulfillment
- **R-1**: Three user types (student, teacher, admin) ✓
- **R-2**: Username/password authentication ✓
- **R-3**: Admin can add courses and assign teachers ✓
- **R-4**: Students can register for and view courses ✓
- **R-5**: Teachers can view courses and student lists ✓

## User Preferences
- Using MongoDB instead of MySQL for NoSQL database
- Bootstrap for modern, responsive UI design
- Well-documented code for showcasing and Q&A sessions
