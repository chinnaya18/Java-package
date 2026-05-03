package com.digitallibrary.util;

import com.digitallibrary.model.Book;
import java.util.ArrayList;
import java.util.List;

/**
 * CloneManager utility class for managing book snapshots and versions.
 * 
 * CLONING MANAGEMENT:
 * 
 * PURPOSE:
 * - Centralized management of book cloning operations
 * - Maintains history of snapshots/versions
 * - Provides utilities for comparing original and clones
 * - Demonstrates different cloning strategies
 * 
 * FEATURES:
 * - Store multiple snapshots (versions) of books
 * - Compare shallow vs deep clones
 * - Track which books are clones of originals
 * - Display clone information
 * 
 * WHY THIS CLASS?
 * - Separates cloning logic from GUI
 * - Provides reusable cloning utilities
 * - Makes code more maintainable
 * - Easier to test cloning behavior
 * 
 * @author Digital Library Team
 * @version 1.0
 */
public class CloneManager {
    
    private List<Book> snapshots;
    private Book originalBook;
    
    /**
     * Constructor initializes snapshot list
     */
    public CloneManager() {
        this.snapshots = new ArrayList<>();
    }
    
    /**
     * Set the original book
     * @param book The original book
     */
    public void setOriginalBook(Book book) {
        this.originalBook = book;
        this.snapshots.clear();
    }
    
    /**
     * Create and store a shallow clone snapshot.
     * 
     * SHALLOW CLONING:
     * - Uses Book.shallowClone() method
     * - Creates new Book object
     * - Shares author reference with original
     * - Modifications to author affect both
     * 
     * @return The shallow cloned book
     * @throws CloneNotSupportedException if cloning not supported
     */
    public Book createShallowSnapshot() throws CloneNotSupportedException {
        if (originalBook == null) {
            return null;
        }
        Book snapshot = originalBook.shallowClone();
        snapshots.add(snapshot);
        return snapshot;
    }
    
    /**
     * Create and store a deep clone snapshot.
     * 
     * DEEP CLONING:
     * - Uses Book.deepClone() method
     * - Creates new Book object with independent author
     * - Author is also cloned
     * - Modifications to author don't affect original
     * 
     * @return The deep cloned book
     * @throws CloneNotSupportedException if cloning not supported
     */
    public Book createDeepSnapshot() throws CloneNotSupportedException {
        if (originalBook == null) {
            return null;
        }
        Book snapshot = originalBook.deepClone();
        snapshots.add(snapshot);
        return snapshot;
    }
    
    /**
     * Create snapshot using serialization-based deep copy.
     * 
     * SERIALIZATION CLONING:
     * - Uses Book.serializationBasedDeepClone() method
     * - Serializes and deserializes book
     * - Guaranteed deep copy of all nested objects
     * - Slower than direct cloning
     * 
     * @return The serialized cloned book
     * @throws Exception if serialization fails
     */
    public Book createSerializedSnapshot() throws Exception {
        if (originalBook == null) {
            return null;
        }
        Book snapshot = originalBook.serializationBasedDeepClone();
        snapshots.add(snapshot);
        return snapshot;
    }
    
    /**
     * Compare original book and a snapshot.
     * Returns information about whether they're independent.
     * 
     * COMPARISON LOGIC:
     * - Checks if objects are same (reference comparison)
     * - Checks if authors are same (reference comparison)
     * - Checks if author data is same (value comparison)
     * - Useful for verifying shallow vs deep clone behavior
     * 
     * @param snapshot The snapshot to compare
     * @return Information string about comparison
     */
    public String compareWithOriginal(Book snapshot) {
        StringBuilder sb = new StringBuilder();
        
        if (originalBook == null || snapshot == null) {
            return "Cannot compare: missing original or snapshot";
        }
        
        // Check if books are same object (reference)
        boolean sameBook = originalBook == snapshot;
        sb.append("Same Book Object? ").append(sameBook).append("\n");
        
        // Check if authors are same object (reference)
        boolean sameAuthor = originalBook.getAuthor() == snapshot.getAuthor();
        sb.append("Same Author Object? ").append(sameAuthor).append("\n");
        
        // Check if author data is same (values)
        boolean sameAuthorData = originalBook.getAuthor() != null && 
                                snapshot.getAuthor() != null &&
                                originalBook.getAuthor().isSameData(snapshot.getAuthor());
        sb.append("Same Author Data? ").append(sameAuthorData).append("\n");
        
        // Determine if this is shallow or deep clone
        if (!sameBook && sameAuthor) {
            sb.append("=> SHALLOW CLONE (shared author reference)");
        } else if (!sameBook && !sameAuthor && sameAuthorData) {
            sb.append("=> DEEP CLONE (independent author copy)");
        } else if (sameBook) {
            sb.append("=> SAME OBJECT (not a clone)");
        } else {
            sb.append("=> UNKNOWN CLONE TYPE");
        }
        
        return sb.toString();
    }
    
    /**
     * Get count of snapshots stored
     * @return Number of snapshots
     */
    public int getSnapshotCount() {
        return snapshots.size();
    }
    
    /**
     * Get a specific snapshot by index
     * @param index The snapshot index
     * @return The snapshot at that index, or null if out of bounds
     */
    public Book getSnapshot(int index) {
        if (index >= 0 && index < snapshots.size()) {
            return snapshots.get(index);
        }
        return null;
    }
    
    /**
     * Get all snapshots
     * @return List of all snapshots
     */
    public List<Book> getAllSnapshots() {
        return new ArrayList<>(snapshots);
    }
    
    /**
     * Clear all snapshots
     */
    public void clearSnapshots() {
        snapshots.clear();
    }
}
