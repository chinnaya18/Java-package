package com.digitallibrary.model;

import java.io.Serializable;

/**
 * Author class representing a book author.
 * 
 * KEY CONCEPTS:
 * - Implements Serializable to allow author objects to be persisted
 * - Reference object used within Book class
 * - Critical for demonstrating SHALLOW vs DEEP cloning
 * 
 * IMMUTABILITY CONSIDERATION:
 * - Strings in Java are immutable, so modifying name field requires reassignment
 * - When cloning, the reference to the string is copied, not the string itself
 * - This is safe because strings cannot be modified
 * 
 * SERIALIZATION:
 * - SerialVersionUID for version control during deserialization
 * - All fields are non-static and non-transient, so both are serialized
 * - Mutable object, so changes affect all references to it
 * 
 * @author Digital Library Team
 * @version 1.0
 */
public class Author implements Serializable {
    
    // Serial version UID for serialization version control
    // If class structure changes, increment this value
    private static final long serialVersionUID = 1L;
    
    private String name;
    private String email;
    
    /**
     * Constructor for creating an author
     * @param name The author's name
     * @param email The author's email
     */
    public Author(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    // ============ GETTERS AND SETTERS ============
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Create a clone of this author.
     * Creates a new Author object with same values.
     * 
     * CLONING EXPLANATION:
     * - Manual cloning (not implementing Cloneable)
     * - Creates new Author instance with copied values
     * - Strings are immutable, so copying reference is safe
     * - Different object in memory, so modifications won't affect original
     * 
     * WHY MANUAL CLONE VS SUPER.CLONE()?
     * - Manual clone is clearer and more explicit
     * - Easier to understand for new objects like Author
     * - Allows complete control over cloning process
     * 
     * @return A new Author instance with same values
     */
    public Author clone() {
        return new Author(this.name, this.email);
    }
    
    @Override
    public String toString() {
        return "Author{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
    
    /**
     * Checks if author data is the same as another author
     * Used for comparison in demonstrations
     * @param other The other Author to compare with
     * @return true if name and email are identical
     */
    public boolean isSameData(Author other) {
        if (other == null) return false;
        return this.name.equals(other.name) && this.email.equals(other.email);
    }
}
