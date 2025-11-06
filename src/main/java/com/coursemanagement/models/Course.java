package com.coursemanagement.models;

import org.bson.Document;
import org.bson.types.ObjectId;

/**
 * Course Model Class
 * 
 * Represents a course in the course management system.
 * Each course has a name, code, description, and assigned teacher.
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class Course {
    
    private ObjectId id;
    private String courseName;
    private String courseCode;
    private String description;
    private ObjectId teacherId;
    private String teacherName;
    
    /**
     * Default constructor
     */
    public Course() {
    }
    
    /**
     * Constructor with all fields
     * 
     * @param courseName Name of the course
     * @param courseCode Unique course code
     * @param description Course description
     * @param teacherId ID of the assigned teacher
     * @param teacherName Name of the assigned teacher
     */
    public Course(String courseName, String courseCode, String description, 
                  ObjectId teacherId, String teacherName) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.description = description;
        this.teacherId = teacherId;
        this.teacherName = teacherName;
    }
    
    /**
     * Converts this Course object to a MongoDB Document
     * 
     * @return Document representation of the course
     */
    public Document toDocument() {
        Document doc = new Document();
        if (id != null) {
            doc.append("_id", id);
        }
        doc.append("courseName", courseName)
           .append("courseCode", courseCode)
           .append("description", description)
           .append("teacherId", teacherId)
           .append("teacherName", teacherName);
        return doc;
    }
    
    /**
     * Creates a Course object from a MongoDB Document
     * 
     * @param doc MongoDB document
     * @return Course object
     */
    public static Course fromDocument(Document doc) {
        if (doc == null) return null;
        
        Course course = new Course();
        course.setId(doc.getObjectId("_id"));
        course.setCourseName(doc.getString("courseName"));
        course.setCourseCode(doc.getString("courseCode"));
        course.setDescription(doc.getString("description"));
        course.setTeacherId(doc.getObjectId("teacherId"));
        course.setTeacherName(doc.getString("teacherName"));
        return course;
    }
    
    // Getters and Setters
    
    public ObjectId getId() {
        return id;
    }
    
    public void setId(ObjectId id) {
        this.id = id;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public String getCourseCode() {
        return courseCode;
    }
    
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public ObjectId getTeacherId() {
        return teacherId;
    }
    
    public void setTeacherId(ObjectId teacherId) {
        this.teacherId = teacherId;
    }
    
    public String getTeacherName() {
        return teacherName;
    }
    
    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", courseCode='" + courseCode + '\'' +
                ", teacherName='" + teacherName + '\'' +
                '}';
    }
}
