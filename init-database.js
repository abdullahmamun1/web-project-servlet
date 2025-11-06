// MongoDB Database Initialization Script
// This script creates sample users and courses in the database
// Run this script with: mongo < init-database.js

// Connect to the database
db = db.getSiblingDB('course_management_db');

// Clear existing collections (optional - remove if you want to keep existing data)
db.users.drop();
db.courses.drop();
db.enrollments.drop();

// Create collections
db.createCollection('users');
db.createCollection('courses');
db.createCollection('enrollments');

// Insert sample users
print("Creating sample users...");

// Admin user
db.users.insertOne({
    username: "admin",
    password: "admin123",
    userType: "ADMIN",
    fullName: "System Administrator"
});

// Teacher users
var teacher1 = db.users.insertOne({
    username: "teacher1",
    password: "teacher123",
    userType: "TEACHER",
    fullName: "Dr. John Smith"
});

var teacher2 = db.users.insertOne({
    username: "teacher2",
    password: "teacher123",
    userType: "TEACHER",
    fullName: "Prof. Sarah Johnson"
});

// Student users
db.users.insertMany([
    {
        username: "student1",
        password: "student123",
        userType: "STUDENT",
        fullName: "Alice Williams"
    },
    {
        username: "student2",
        password: "student123",
        userType: "STUDENT",
        fullName: "Bob Anderson"
    },
    {
        username: "student3",
        password: "student123",
        userType: "STUDENT",
        fullName: "Charlie Brown"
    }
]);

print("Sample users created successfully!");

// Insert sample courses
print("Creating sample courses...");

db.courses.insertMany([
    {
        courseName: "Web Engineering",
        courseCode: "CSE-446",
        description: "Learn web development with Java Servlets, JSP, and MongoDB",
        teacherId: teacher1.insertedId,
        teacherName: "Dr. John Smith"
    },
    {
        courseName: "Database Systems",
        courseCode: "CSE-304",
        description: "Introduction to relational and NoSQL databases",
        teacherId: teacher2.insertedId,
        teacherName: "Prof. Sarah Johnson"
    },
    {
        courseName: "Software Engineering",
        courseCode: "CSE-305",
        description: "Software development lifecycle and best practices",
        teacherId: teacher1.insertedId,
        teacherName: "Dr. John Smith"
    }
]);

print("Sample courses created successfully!");

// Display summary
print("\n=== Database Initialization Complete ===");
print("Users created: " + db.users.count());
print("Courses created: " + db.courses.count());
print("\n=== Login Credentials ===");
print("Admin: username=admin, password=admin123");
print("Teacher: username=teacher1, password=teacher123");
print("Student: username=student1, password=student123");
print("\nYou can now start the application!");
