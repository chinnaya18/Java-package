package com.digitallibrary.model;

import java.io.Serializable;

/**
 * Book class representing a digital library book.
 * 
 * KEY CONCEPTS - OBJECT CLONING:
 * 
 * WHAT IS CLONING?
 * - Process of creating an identical copy of an object
 * - Different from reference copying (assignment)
 * - Cloning creates new object in memory
 * - Two independent objects after cloning
 * 
 * WHY IS CLONING NEEDED?
 * - Create snapshots of objects at specific points in time
 * - Avoid unintended modifications affecting original
 * - Maintain multiple versions of data
 * - Test scenarios without affecting production data
 * 
 * REFERENCE COPYING vs CLONING:
 * - Reference copy: Book book2 = book1; (same object, two references)
 * - Cloning: Book book2 = book1.clone(); (new object, independent)
 * 
 * CLONEABLE INTERFACE:
 * - Marker interface (no methods to implement)
 * - Permission contract: "This class allows cloning"
 * - Without implementing, clone() throws CloneNotSupportedException
 * 
 * WHAT HAPPENS WITHOUT CLONEABLE?
 * - super.clone() throws CloneNotSupportedException
 * - Object.clone() checks if class implements Cloneable
 * - Runtime protection against unintended cloning
 * 
 * SHALLOW CLONING (DEFAULT):
 * - super.clone() creates bit-by-bit copy
 * - Primitive fields: Values are duplicated
 * - Reference fields: Only reference is copied (shared object)
 * - Problem: Modifications to shared objects affect all copies
 * 
 * DEEP CLONING (MANUAL):
 * - After super.clone(), manually clone reference fields
 * - Creates independent copy of all nested objects
 * - Solution: Modifications affect only this copy
 * 
 * PRIMITIVE vs REFERENCE COPYING:
 * - Primitives (int, double, boolean): Value copied, completely independent
 * - References (Objects): Address copied, both point to same object
 * - This difference is fundamental to shallow vs deep cloning
 * 
 * IMMUTABLE OBJECTS:
 * - String is immutable in Java
 * - Copying string reference is safe (cannot be modified)
 * - Strings don't need deep cloning
 * 
 * COVARIANT RETURN TYPES:
 * - Subclass can override method with more specific return type
 * - Here: clone() returns Book (more specific) instead of Object
 * - Eliminates casting, improves type safety
 * - Supported in Java 5+
 * 
 * @author Digital Library Team
 * @version 1.0
 */
public class Book implements Cloneable, Serializable {
    
    // Serial version UID for serialization version control
    private static final long serialVersionUID = 1L;
    
    // IMPORTANT: Note that Book implements both Cloneable and Serializable
    // Cloneable for cloning support
    // Serializable for persistence (saving/loading to files)
    
    // Instance fields - These are copied in clone()
    private String title;
    private double price;
    private Author author;
    
    /**
     * Constructor for creating a book
     * @param title The book's title
     * @param price The book's price
     * @param author The book's author
     */
    public Book(String title, double price, Author author) {
        this.title = title;
        this.price = price;
        this.author = author;
    }
    
    // ============ GETTERS AND SETTERS ============
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public Author getAuthor() {
        return author;
    }
    
    public void setAuthor(Author author) {
        this.author = author;
    }
    
    /**
     * Copy Constructor - Alternative cloning method (BONUS FEATURE).
     * 
     * ADVANTAGES:
     * - More explicit and readable than clone()
     * - Type-safe without casting
     * - Can be called directly with 'new' keyword
     * - Perform customized copying logic
     * 
     * DISADVANTAGES:
     * - Must call explicitly (not polymorphic like clone())
     * - Requires separate implementation if both constructors are needed
     * - More boilerplate code
     * 
     * WHEN TO USE:
     * - Copying is a primary operation
     * - Want explicit control over copying process
     * - Prefer readable code over clone() interface
     * 
     * @param other The Book object to copy
     */
    public Book(Book other) {
        this.title = other.title;
        this.price = other.price;
        // Deep copy of author
        this.author = other.author != null ? other.author.clone() : null;
    }
    
    /**
     * Shallow Clone method (returns Book - COVARIANT RETURN TYPE).
     * 
     * COVARIANT RETURN TYPE:
     * - Parent (Object) method returns Object
     * - This method returns Book (more specific/subtype)
     * - Java allows this because Book IS-A Object
     * - Eliminates casting: Book b = original.clone();
     *   (Without covariant: Object o = original.clone(); Book b = (Book)o;)
     * 
     * SHALLOW CLONING PROCESS:
     * 1. super.clone() creates bit-by-bit copy
     * 2. Returns copy with SAME author reference
     * 3. Both original and clone share author object
     * 4. Modifying author affects both copies
     * 
     * SHALLOW CLONING EFFECT:
     * - Original: Book → Author (John, john@mail.com)
     * - Clone: Book → Author (SAME John object)
     * - If author.setName("Jane"), both books see "Jane"
     * - Problem: Unintended side effects
     * 
     * WHY CALLED "SHALLOW"?
     * - Only copies first level of references
     * - Doesn't go deeper into nested objects
     * - Like a "shallow" copy - doesn't penetrate deep
     * 
     * @return A shallow clone of this Book
     * @throws CloneNotSupportedException if cloning fails (shouldn't happen)
     */
    public Book shallowClone() throws CloneNotSupportedException {
        // Step 1: Perform shallow clone using super.clone()
        // This copies title (String reference), price (primitive), and author (reference)
        return (Book) super.clone();
    }
    
    /**
     * Deep Clone method with COVARIANT RETURN TYPE (BONUS FEATURE).
     * 
     * DEEP CLONING PROCESS:
     * 1. Call super.clone() for shallow copy
     * 2. Manually clone the author field
     * 3. Now this clone has independent author object
     * 4. Modifications don't affect original
     * 
     * DEEP CLONING EFFECT:
     * - Original: Book → Author1 (John, john@mail.com)
     * - Clone: Book → Author2 (NEW John copy)
     * - If clone author.setName("Jane"), only clone sees "Jane"
     * - Original still has "John"
     * - Solution: True independence
     * 
     * WHY CALLED "DEEP"?
     * - Copies all levels of references
     * - Goes deeper into nested objects
     * - Like a "deep" copy - penetrates deep into structure
     * 
     * LIMITATIONS:
     * - Only clones one level deep (author level)
     * - If author had nested objects, would need recursive cloning
     * - More complex data structures need more complex cloning logic
     * 
     * @return A deep clone of this Book with independent author
     * @throws CloneNotSupportedException if cloning fails (shouldn't happen)
     */
    public Book deepClone() throws CloneNotSupportedException {
        // Step 1: Perform shallow clone
        Book clonedBook = (Book) super.clone();
        
        // Step 2: Deep copy the author to make independent copy
        if (this.author != null) {
            clonedBook.author = this.author.clone();
        }
        
        // Step 3: Return cloned book with independent author
        return clonedBook;
    }
    
    /**
     * Serialization-based deep copy method (BONUS FEATURE).
     * 
     * SERIALIZATION-BASED CLONING:
     * - Alternative to Cloneable interface
     * - Uses object serialization for deep copy
     * - Automatically handles all nested objects
     * 
     * ADVANTAGES:
     * - Automatically deep copies all fields
     * - No need to manually clone nested objects
     * - Handles complex object hierarchies
     * - Works even if nested objects aren't Cloneable
     * 
     * DISADVANTAGES:
     * - Much slower than Object.clone()
     * - All fields must be Serializable
     * - Uses I/O operations (disk/memory intensive)
     * - Can throw checked exceptions
     * 
     * HOW IT WORKS:
     * 1. Serialize object to bytes (ObjectOutputStream)
     * 2. Deserialize bytes back to object (ObjectInputStream)
     * 3. Result is completely independent copy
     * 
     * USE CASES:
     * - Complex object graphs with many nested objects
     * - When Cloneable is not available
     * - When you need guaranteed deep copy
     * - Less frequent operations (performance not critical)
     * 
     * NOTE: Requires java.io imports and Book to implement Serializable
     * 
     * @return A deep clone via serialization
     * @throws Exception if serialization/deserialization fails
     */
    public Book serializationBasedDeepClone() throws Exception {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(baos);
        oos.writeObject(this);
        oos.close();
        
        java.io.ByteArrayInputStream bais = new java.io.ByteArrayInputStream(baos.toByteArray());
        java.io.ObjectInputStream ois = new java.io.ObjectInputStream(bais);
        Book clonedBook = (Book) ois.readObject();
        ois.close();
        
        return clonedBook;
    }
    
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", price=" + price +
                ", author=" + author +
                '}';
    }
    
    /**
     * Gets detailed information about this book
     * @return Formatted string with all details
     */
    public String getDetailedInfo() {
        return String.format("Book: %s | Price: $%.2f | Author: %s | Author Email: %s",
                title, price, author.getName(), author.getEmail());
    }
}
