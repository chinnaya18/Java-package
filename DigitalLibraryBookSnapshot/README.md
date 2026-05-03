# Digital Library Book Snapshot System

A comprehensive Java project demonstrating Object Cloning, Covariant Return Types, Serialization, and Exception Handling using AWT GUI in a digital library context.

## Project Structure

```
DigitalLibraryBookSnapshot/
├── src/
│   └── com/digitallibrary/
│       ├── app/
│       │   └── MainApp.java           (Entry point)
│       ├── gui/
│       │   └── LibraryFrame.java      (AWT GUI Interface)
│       ├── model/
│       │   ├── Book.java             (Main class with cloning)
│       │   └── Author.java           (Reference object)
│       ├── util/
│       │   ├── FileManager.java      (Serialization utilities)
│       │   └── CloneManager.java     (Cloning management)
│       └── exception/
│           └── InvalidBookException.java (Custom exception)
└── README.md                          (This file)
```

## Key Features

### 1. **Object Cloning**
   - **Shallow Cloning**: Using `Object.clone()` via `super.clone()`
   - **Deep Cloning**: Manually cloning nested Author objects
   - **Comparison**: Visual demonstration of shallow vs deep effects
   - **Covariant Return Types**: `clone()` returns `Book` not `Object`

### 2. **Covariant Return Types**
   - `shallowClone()` returns `Book` (specific type)
   - `deepClone()` returns `Book` (specific type)
   - No casting needed: `Book b = original.deepClone();`
   - Improves code readability and type safety

### 3. **Serialization**
   - Save Book objects to file using `ObjectOutputStream`
   - Load Book objects from file using `ObjectInputStream`
   - Full object state persistence including nested Author
   - Serialization-based deep copy as alternative method

### 4. **Exception Handling**
   - Custom `InvalidBookException` for validation
   - Validates: book title, price, author name
   - try-catch-finally patterns for resource management
   - User-friendly error messages in GUI

### 5. **AWT GUI**
   - Input fields for book and author information
   - 8 action buttons for different operations
   - Real-time output console for results display
   - Interactive demonstration of cloning effects

## How to Compile

### Option 1: Command Line (Windows PowerShell)
```powershell
cd "c:\Users\rebul\Desktop\OneDrive\PSG sem 2\Java package\DigitalLibraryBookSnapshot"
javac -d bin -sourcepath src src/com/digitallibrary/app/MainApp.java
```

### Option 2: Command Line (Manual compilation)
```powershell
cd "c:\Users\rebul\Desktop\OneDrive\PSG sem 2\Java package\DigitalLibraryBookSnapshot\src"
javac -d ..\bin com\digitallibrary\exception\InvalidBookException.java
javac -d ..\bin com\digitallibrary\model\Author.java
javac -d ..\bin com\digitallibrary\model\Book.java
javac -d ..\bin com\digitallibrary\util\FileManager.java
javac -d ..\bin com\digitallibrary\util\CloneManager.java
javac -d ..\bin com\digitallibrary\gui\LibraryFrame.java
javac -d ..\bin com\digitallibrary\app\MainApp.java
```

### Option 3: Using IDE
- Import the project as Java project
- Use IDE's compile/build features
- Or use VS Code with Java Extension Pack

## How to Run

```powershell
cd "c:\Users\rebul\Desktop\OneDrive\PSG sem 2\Java package\DigitalLibraryBookSnapshot"
java -cp bin com.digitallibrary.app.MainApp
```

## Usage Guide

### 1. **Create Book**
   - Enter Title, Price, Author Name, and Email
   - Click "Create Book" button
   - Output shows created book details

### 2. **Snapshot (Shallow)**
   - Click after creating a book
   - Shows shared author reference (same object ID)
   - Demonstrates shallow cloning

### 3. **Snapshot (Deep)**
   - Click after creating a book
   - Shows independent author copy (different object ID)
   - Demonstrates deep cloning with covariant return type

### 4. **Modify Author**
   - Modifies author in both snapshots
   - Shows how shallow snapshot affects original (shared reference)
   - Shows how deep snapshot doesn't affect original (independent copy)
   - Visual demonstration of cloning differences

### 5. **Save Version**
   - Saves current book to `book_snapshot.dat`
   - Uses serialization to persist state
   - Shows saved book details

### 6. **Load Version**
   - Loads book from `book_snapshot.dat`
   - Uses deserialization to restore state
   - Shows loaded book details

### 7. **Compare**
   - Analyzes relationship between original and snapshots
   - Shows object identity comparisons
   - Determines if clone is shallow or deep

## Code Concepts Explained

### Marker Interface (Cloneable)
```java
public class Book implements Cloneable {
    // Cloneable has no methods - it's just a contract
    // Tells JVM "This class can be cloned"
}
```

### Shallow Clone
```java
// Shares reference to nested objects
public Book shallowClone() throws CloneNotSupportedException {
    return (Book) super.clone();
    // Both books point to SAME Author object
}
```

### Deep Clone with Covariant Return Type
```java
// Returns Book (more specific type than Object)
// Independently copies nested objects
public Book deepClone() throws CloneNotSupportedException {
    Book clonedBook = (Book) super.clone();
    if (this.author != null) {
        clonedBook.author = this.author.clone();
    }
    return clonedBook;
}
```

### Serialization
```java
// Save
ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));
oos.writeObject(book);

// Load
ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
Book book = (Book) ois.readObject();
```

### Custom Exception
```java
if (price < 0) {
    throw new InvalidBookException("Price cannot be negative!");
}
```

## Important Concepts

### Static Fields
- Not copied in `clone()`
- Belong to class, not instance
- Shared across all instances

### Transient Fields
- Marked with `transient` keyword
- Not serialized
- Restore to default value after deserialization
- Useful for non-persistent data

### Final Fields
- Can still be cloned and serialized
- Cannot be reassigned after construction
- Useful for immutable objects

### SerialVersionUID
- Used for version control in serialization
- Must match during deserialization
- Increment if class structure changes

### Immutable Objects (String)
- Strings are immutable in Java
- Copying string reference is safe
- Modifications create new String objects
- No deep cloning needed for strings

## Sample Workflow

1. **Create Book**: "Java Programming", $50.99, John Doe, john@example.com
2. **Snapshot (Shallow)**: Shows shared author reference
3. **Snapshot (Deep)**: Shows independent author copy
4. **Modify Author**: Changes author in both snapshots
   - Shallow: Original book's author ALSO changes
   - Deep: Original book's author STAYS the same
5. **Save Version**: Persists current book to file
6. **Load Version**: Restores book from file
7. **Compare**: Analyzes clone type and object relationships

## Files Generated

After running the application, you may see:
- `book_snapshot.dat` - Serialized book file

## Troubleshooting

**ClassNotFoundException during deserialization:**
- Ensure Book class is in classpath
- Check Java version compatibility

**CloneNotSupportedException:**
- Verify class implements Cloneable
- Check if clone() method exists

**FileNotFoundException:**
- Create book and save before loading
- Check file path permissions

**InvalidBookException:**
- Ensure all fields have valid values
- Title cannot be empty
- Price must be >= 0
- Author name cannot be empty

## Real-World Applications

This project demonstrates patterns used in:
- **Version Control Systems**: Snapshots of code
- **Database Systems**: Transaction snapshots
- **Document Management**: Document versioning
- **Configuration Management**: Config snapshots
- **Backup Systems**: Creating backups at specific times

## Design Patterns

- **Composition**: Book contains Author
- **Utility Pattern**: FileManager and CloneManager
- **MVC**: Model (Book, Author), View (GUI), Control (Manager classes)
- **Factory**: CloneManager creates different clone types

## Learning Objectives

- ✓ Implement Cloneable interface and override clone()
- ✓ Understand shallow vs deep cloning
- ✓ Use covariant return types effectively
- ✓ Implement Serializable for persistence
- ✓ Create custom exceptions
- ✓ Validate input with exception handling
- ✓ Build AWT GUI with event handling
- ✓ Organize code with proper package structure
- ✓ Understand marker interfaces
- ✓ Compare object references vs values

## Author
Digital Library Team
Version 1.0

## License
Educational Use
