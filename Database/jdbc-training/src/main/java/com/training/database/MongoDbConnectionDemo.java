package com.training.database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDbConnectionDemo {

    private static final String URI = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "training_db";
    private static final String COLLECTION_NAME = "students";

    public static void main(String[] args) {
        System.out.println("=== MongoDB Connection Demo ===");

        // Keep this short: connect, insert a sample document, read it back, then clean up.
        try (MongoClient mongoClient = openConnection()) {
            MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);
            MongoCollection<Document> collection = database.getCollection(COLLECTION_NAME);

            Document sampleStudent = new Document("name", "Alice")
                    .append("course", "Mongo Basics")
                    .append("active", true);

            collection.insertOne(sampleStudent);

            Document savedStudent = collection.find(new Document("_id", sampleStudent.getObjectId("_id"))).first();
            System.out.println("URI: " + URI);
            System.out.println("Inserted document id: " + sampleStudent.getObjectId("_id"));
            System.out.println("Read back: " + savedStudent);

            collection.deleteOne(new Document("_id", sampleStudent.getObjectId("_id")));
        } catch (Exception e) {
            System.err.println("MongoDB connection failed: " + e.getMessage());
        }
    }

    private static MongoClient openConnection() {
        return MongoClients.create(URI);
    }
}
