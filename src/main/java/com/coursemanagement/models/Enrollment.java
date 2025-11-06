package com.coursemanagement.models;

import org.bson.Document;
import org.bson.types.ObjectId;
import java.util.Date;

/**
 * Enrollment Model Class
 * 
 * Represents a student's enrollment in a course.
 * Links students to courses with enrollment date tracking.
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class Enrollment {
    
    private ObjectId id;
    private ObjectId studentId;
    private String studentName;
    private ObjectId courseId;
    private String courseName;
    private String courseCode;
    private Date enrollmentDate;
    
    /**
     * Default constructor
     */
    public Enrollment() {
        this.enrollmentDate = new Date();
    }
    
    /**
     * Constructor with all fields
     * 
     * @param studentId ID of the student
     * @param studentName Name of the student
     * @param courseId ID of the course
     * @param courseName Name of the course
     * @param courseCode Code of the course
     */
    public Enrollment(ObjectId studentId, String studentName, ObjectId courseId, 
                     String courseName, String courseCode) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.enrollmentDate = new Date();
    }
    
    /**
     * Converts this Enrollment object to a MongoDB Document
     * 
     * @return Document representation of the enrollment
     */
    public Document toDocument() {
        Document doc = new Document();
        if (id != null) {
            doc.append("_id", id);
        }
        doc.append("studentId", studentId)
           .append("studentName", studentName)
           .append("courseId", courseId)
           .append("courseName", courseName)
           .append("courseCode", courseCode)
           .append("enrollmentDate", enrollmentDate);
        return doc;
    }
    
    /**
     * Creates an Enrollment object from a MongoDB Document
     * 
     * @param doc MongoDB document
     * @return Enrollment object
     */
    public static Enrollment fromDocument(Document doc) {
        if (doc == null) return null;
        
        Enrollment enrollment = new Enrollment();
        enrollment.setId(doc.getObjectId("_id"));
        enrollment.setStudentId(doc.getObjectId("studentId"));
        enrollment.setStudentName(doc.getString("studentName"));
        enrollment.setCourseId(doc.getObjectId("courseId"));
        enrollment.setCourseName(doc.getString("courseName"));
        enrollment.setCourseCode(doc.getString("courseCode"));
        enrollment.setEnrollmentDate(doc.getDate("enrollmentDate"));
        return enrollment;
    }
    
    // Getters and Setters
    
    public ObjectId getId() {
        return id;
    }
    
    public void setId(ObjectId id) {
        this.id = id;
    }
    
    public ObjectId getStudentId() {
        return studentId;
    }
    
    public void setStudentId(ObjectId studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public ObjectId getCourseId() {
        return courseId;
    }
    
    public void setCourseId(ObjectId courseId) {
        this.courseId = courseId;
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
    
    public Date getEnrollmentDate() {
        return enrollmentDate;
    }
    
    public void setEnrollmentDate(Date enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    
    @Override
    public String toString() {
        return "Enrollment{" +
                "studentName='" + studentName + '\'' +
                ", courseName='" + courseName + '\'' +
                ", enrollmentDate=" + enrollmentDate +
                '}';
    }
}
