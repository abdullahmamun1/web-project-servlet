package com.coursemanagement.utils;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 * MongoDB Connection Utility Class
 * 
 * This class provides a singleton instance for MongoDB database connection.
 * It manages the connection lifecycle and provides access to the database.
 * 
 * Reference: https://www.journaldev.com/4011/mongodb-java-servlet-web-application-example-tutorial
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class MongoDBUtil {
    
    // MongoDB connection string - update this with your MongoDB instance
    private static final String CONNECTION_STRING = "mongodb://testdb:admin123@ac-c01whuk-shard-00-00.lggnljw.mongodb.net:27017,ac-c01whuk-shard-00-01.lggnljw.mongodb.net:27017,ac-c01whuk-shard-00-02.lggnljw.mongodb.net:27017/?replicaSet=atlas-5buyq0-shard-0&ssl=true&authSource=admin";
    
    // Database name
    private static final String DATABASE_NAME = "course_management_db";
    
    // Singleton instance
    private static MongoClient mongoClient = null;
    private static MongoDatabase database = null;
    
    /**
     * Private constructor to prevent instantiation
     */
    private MongoDBUtil() {
    }
    
    /**
     * Gets the MongoDB client instance (singleton pattern)
     * Creates a new connection if it doesn't exist
     * 
     * @return MongoClient instance
     */
    public static synchronized MongoClient getMongoClient() {
        if (mongoClient == null) {
            try {
                mongoClient = MongoClients.create(CONNECTION_STRING);
                System.out.println("MongoDB connection established successfully");
            } catch (Exception e) {
                System.err.println("Error connecting to MongoDB: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return mongoClient;
    }
    
    /**
     * Gets the database instance
     * 
     * @return MongoDatabase instance
     */
    public static synchronized MongoDatabase getDatabase() {
        if (database == null) {
            MongoClient client = getMongoClient();
            if (client != null) {
                database = client.getDatabase(DATABASE_NAME);
                System.out.println("Database '" + DATABASE_NAME + "' accessed successfully");
            }
        }
        return database;
    }
    
    /**
     * Closes the MongoDB connection
     * Should be called when the application shuts down
     */
    public static synchronized void close() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            database = null;
            System.out.println("MongoDB connection closed");
        }
    }
}
