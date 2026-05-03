package com.digitallibrary.app;

import com.digitallibrary.gui.LibraryFrame;

/**
 * Main application entry point for Digital Library Book Snapshot System.
 * 
 * PROJECT OVERVIEW:
 * 
 * This application demonstrates key Java concepts:
 * 
 * 1. OBJECT CLONING:
 *    - Cloneable interface (marker interface)
 *    - clone() method override
 *    - Shallow vs Deep cloning with real-world context
 *    - Reference vs Primitive variable copying
 *    - Covariant return types for cleaner APIs
 * 
 * 2. SERIALIZATION:
 *    - Serializable interface
 *    - ObjectOutputStream/ObjectInputStream
 *    - Save/Load book objects to/from files
 *    - Object state persistence
 *    - Serialization as alternative deep copy method
 * 
 * 3. EXCEPTION HANDLING:
 *    - Custom exception: InvalidBookException
 *    - Input validation (title, price, author name)
 *    - try-catch-finally blocks
 *    - User-friendly error messages
 * 
 * 4. AWT GUI:
 *    - Interactive graphical user interface
 *    - User input handling
 *    - Real-time output display
 *    - Event-driven programming
 * 
 * REAL-WORLD APPLICATION:
 * - Digital library managing book metadata
 * - Creating snapshots of book information at different times
 * - Updating author information and observing effects
 * - Persisting book versions to disk
 * - Comparing different versions of the same book
 * 
 * PACKAGE STRUCTURE:
 *    model/          - Book, Author classes
 *    util/           - FileManager, CloneManager classes
 *    exception/      - InvalidBookException class
 *    gui/            - LibraryFrame class (AWT GUI)
 *    app/            - MainApp class (entry point)
 * 
 * DESIGN PATTERNS USED:
 *    - Composition: Book contains Author
 *    - Utility Pattern: FileManager and CloneManager for utilities
 *    - MVC Pattern: Model (Book, Author), View (LibraryFrame), Utils (Manager classes)
 *    - Factory Pattern: CloneManager creates different types of clones
 * 
 * KEY LEARNINGS:
 *    - Why Cloneable is a marker interface
 *    - Difference between shallow and deep cloning
 *    - Real-world impact of shared references
 *    - When and how to use serialization
 *    - How to implement custom exceptions
 *    - Covariant return types for API design
 *    - Proper exception handling patterns
 * 
 * @author Digital Library Team
 * @version 1.0
 */
public class MainApp {
    
    /**
     * Main method - Entry point of the application.
     * 
     * Creates and displays the LibraryFrame GUI for user interaction.
     * Uses EventQueue to ensure GUI creation on Event Dispatch Thread.
     * 
     * WHY EventQueue.invokeLater()?
     * - AWT components must be created on Event Dispatch Thread
     * - Ensures thread safety for GUI operations
     * - Prevents potential race conditions
     * - Standard practice for AWT/Swing applications
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Schedule GUI creation on Event Dispatch Thread
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LibraryFrame();
            }
        });
    }
}
