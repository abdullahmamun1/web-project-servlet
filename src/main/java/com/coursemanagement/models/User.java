package com.coursemanagement.models;

import org.bson.Document;
import org.bson.types.ObjectId;

/**
 * User Model Class
 * 
 * Represents a user in the course management system.
 * Supports three user types: STUDENT, TEACHER, and ADMIN.
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class User {
    
    private ObjectId id;
    private String username;
    private String password;
    private UserType userType;
    private String fullName;
    
    /**
     * Enum for user types
     */
    public enum UserType {
        STUDENT, TEACHER, ADMIN
    }
    
    /**
     * Default constructor
     */
    public User() {
    }
    
    /**
     * Constructor with all fields
     * 
     * @param username User's username
     * @param password User's password
     * @param userType User's role (STUDENT, TEACHER, or ADMIN)
     * @param fullName User's full name
     */
    public User(String username, String password, UserType userType, String fullName) {
        this.username = username;
        this.password = password;
        this.userType = userType;
        this.fullName = fullName;
    }
    
    /**
     * Converts this User object to a MongoDB Document
     * 
     * @return Document representation of the user
     */
    public Document toDocument() {
        Document doc = new Document();
        if (id != null) {
            doc.append("_id", id);
        }
        doc.append("username", username)
           .append("password", password)
           .append("userType", userType.toString())
           .append("fullName", fullName);
        return doc;
    }
    
    /**
     * Creates a User object from a MongoDB Document
     * 
     * @param doc MongoDB document
     * @return User object
     */
    public static User fromDocument(Document doc) {
        if (doc == null) return null;
        
        User user = new User();
        user.setId(doc.getObjectId("_id"));
        user.setUsername(doc.getString("username"));
        user.setPassword(doc.getString("password"));
        user.setUserType(UserType.valueOf(doc.getString("userType")));
        user.setFullName(doc.getString("fullName"));
        return user;
    }
    
    // Getters and Setters
    
    public ObjectId getId() {
        return id;
    }
    
    public void setId(ObjectId id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public UserType getUserType() {
        return userType;
    }
    
    public void setUserType(UserType userType) {
        this.userType = userType;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", userType=" + userType +
                ", fullName='" + fullName + '\'' +
                '}';
    }
}
