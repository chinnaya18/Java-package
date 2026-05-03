package com.digitallibrary.util;

import com.digitallibrary.model.Book;
import java.io.*;

/**
 * FileManager utility class for serializing and deserializing Book objects.
 * 
 * SERIALIZATION CONCEPTS:
 * 
 * WHAT IS SERIALIZATION?
 * - Process of converting object to byte stream
 * - Byte stream can be saved to file or sent over network
 * - Reverse process is deserialization (bytes back to object)
 * - Enables persistent storage of object state
 * 
 * WHY SERIALIZE?
 * - Persistence: Save book catalog to disk
 * - Transmission: Send books over network
 * - Caching: Store in database
 * - Backup: Create backups of data
 * 
 * HOW SERIALIZATION WORKS:
 * 1. Object implements Serializable interface
 * 2. ObjectOutputStream converts object to byte stream
 * 3. Bytes are written to file/network
 * 4. ObjectInputStream reads bytes and reconstructs object
 * 5. All referenced objects must also be Serializable
 * 
 * SERIALIZABLE INTERFACE:
 * - Marker interface (no methods to implement)
 * - Tells JVM "This class can be serialized"
 * - Any non-Serializable field prevents serialization
 * - Checked at runtime during serialization
 * 
 * STATIC FIELDS:
 * - NOT serialized (belong to class, not instance)
 * - Shared across all instances
 * - Example: private static int bookCount;
 * - Unchanged after deserialization
 * 
 * TRANSIENT FIELDS:
 * - Marked with 'transient' keyword
 * - NOT serialized, NOT included in byte stream
 * - Useful for non-persistent data
 * - Restores to default value after deserialization
 * - Example: private transient DatabaseConnection conn;
 * 
 * FINAL FIELDS:
 * - Can still be serialized
 * - Final value is serialized
 * - During deserialization, final fields get their values
 * - Cannot be reassigned, but constructor can set them
 * 
 * SERIAL VERSION UID:
 * - Static long field: private static final long serialVersionUID
 * - Used for version control during deserialization
 * - JVM checks UID matches when reading object
 * - Mismatch throws InvalidClassException
 * - Increment UID when class structure changes
 * 
 * SERIALIZATION AS DEEP COPY:
 * - Serialize object to byte array
 * - Deserialize byte array to new object
 * - Result is completely independent copy
 * - Automatically handles all nested objects
 * 
 * @author Digital Library Team
 * @version 1.0
 */
public class FileManager {
    
    /**
     * Saves a Book object to a file using serialization.
     * 
     * SERIALIZATION PROCESS:
     * 1. Create FileOutputStream to write bytes to file
     * 2. Create ObjectOutputStream wrapping FileOutputStream
     * 3. Call writeObject() to serialize Book object
     * 4. Close streams (prevents data loss)
     * 
     * EXCEPTION HANDLING:
     * - FileNotFoundException: File path doesn't exist or can't be created
     * - IOException: I/O error during writing
     * - NotSerializableException: Book or its fields not Serializable
     * 
     * RESOURCE MANAGEMENT:
     * - Uses try-finally to ensure streams are closed
     * - Even if exception occurs, streams are properly released
     * - Prevents resource leaks
     * 
     * @param book The Book object to save
     * @param filename The file path to save to
     * @throws IOException if I/O error occurs during serialization
     */
    public static void saveBook(Book book, String filename) throws IOException {
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        
        try {
            // Create file output stream to write to file
            fos = new FileOutputStream(filename);
            
            // Create object output stream wrapping file stream
            oos = new ObjectOutputStream(fos);
            
            // Serialize the book object
            // This calls writeObject on all Serializable fields
            oos.writeObject(book);
            
            // Flush to ensure all data is written to disk
            oos.flush();
            
        } finally {
            // Always close streams to free resources and ensure data is written
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException e) {
                    System.err.println("Error closing ObjectOutputStream: " + e.getMessage());
                }
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileOutputStream: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Loads a Book object from a file using deserialization.
     * 
     * DESERIALIZATION PROCESS:
     * 1. Create FileInputStream to read bytes from file
     * 2. Create ObjectInputStream wrapping FileInputStream
     * 3. Call readObject() to deserialize Book object
     * 4. Cast result to Book (unchecked, but safe here)
     * 5. Close streams
     * 
     * EXCEPTION HANDLING:
     * - FileNotFoundException: File doesn't exist
     * - IOException: I/O error during reading
     * - ClassNotFoundException: Book class definition not found at deserialization time
     * - InvalidClassException: Class or serialVersionUID mismatch
     * 
     * WHY UNCHECKED CAST?
     * - readObject() returns Object type
     * - We know it's Book from serialization context
     * - Compiler warns: "unchecked cast"
     * - Safe because we saved a Book earlier
     * - Could use @SuppressWarnings("unchecked") if needed
     * 
     * OBJECT RECONSTRUCTION:
     * - JVM calls readObject() on each field
     * - Constructor is NOT called during deserialization
     * - Fields are set directly from byte stream
     * - Objects must be in same state as when serialized
     * 
     * @param filename The file path to load from
     * @return The deserialized Book object
     * @throws IOException if I/O error occurs
     * @throws ClassNotFoundException if Book class not found
     */
    public static Book loadBook(String filename) throws IOException, ClassNotFoundException {
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        
        try {
            // Create file input stream to read from file
            fis = new FileInputStream(filename);
            
            // Create object input stream wrapping file stream
            ois = new ObjectInputStream(fis);
            
            // Deserialize the object
            // Reconstructs object from byte stream
            Book book = (Book) ois.readObject();
            
            return book;
            
        } finally {
            // Always close streams to free resources
            if (ois != null) {
                try {
                    ois.close();
                } catch (IOException e) {
                    System.err.println("Error closing ObjectInputStream: " + e.getMessage());
                }
            }
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    System.err.println("Error closing FileInputStream: " + e.getMessage());
                }
            }
        }
    }
    
    /**
     * Checks if a file exists and is readable.
     * 
     * FILE EXISTENCE CHECK:
     * - File.exists(): Returns true if file exists
     * - File.canRead(): Returns true if file is readable
     * - Both must be true for safe loading
     * 
     * @param filename The file path to check
     * @return true if file exists and is readable, false otherwise
     */
    public static boolean fileExists(String filename) {
        File file = new File(filename);
        return file.exists() && file.canRead();
    }
    
    /**
     * Gets file size in bytes.
     * Useful for checking if serialized file is reasonable size.
     * 
     * @param filename The file path
     * @return Size in bytes, or -1 if file doesn't exist
     */
    public static long getFileSize(String filename) {
        File file = new File(filename);
        return file.exists() ? file.length() : -1;
    }
}
