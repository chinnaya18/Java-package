package com.digitallibrary.gui;

import com.digitallibrary.exception.InvalidBookException;
import com.digitallibrary.model.Book;
import com.digitallibrary.model.Author;
import com.digitallibrary.util.FileManager;
import com.digitallibrary.util.CloneManager;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

/**
 * GUI Frame for Digital Library Book Snapshot System.
 * 
 * FEATURES:
 * - Create books with validation
 * - Take snapshots (shallow and deep cloning)
 * - Compare original and snapshots
 * - Modify authors and observe effects
 * - Save and load books via serialization
 * - Handle exceptions with user-friendly messages
 * - Attractive GUI with organized sections
 * 
 * AWT COMPONENTS:
 * - Frame: Main window container
 * - TextFields: Input for book data
 * - Buttons: Action triggers
 * - TextArea: Output display
 * - Labels: Field descriptions
 * - Panel: Layout organization with colors
 * 
 * EXCEPTION HANDLING:
 * - try-catch blocks in action listeners
 * - Validates input before creating objects
 * - Displays error messages in TextArea
 * 
 * @author Digital Library Team
 * @version 1.0
 */
public class LibraryFrame extends Frame implements ActionListener {
    
    // UI Components
    private TextField titleField;
    private TextField priceField;
    private TextField authorNameField;
    private TextField emailField;
    
    private Button createButton;
    private Button shallowSnapshotButton;
    private Button deepSnapshotButton;
    private Button modifyAuthorButton;
    private Button saveButton;
    private Button loadButton;
    private Button compareButton;
    private Button clearButton;
    
    private TextArea outputArea;
    
    // Book management
    private Book currentBook;
    private Book shallowSnapshot;
    private Book deepSnapshot;
    
    // Clone manager for version management
    private CloneManager cloneManager;
    
    // File path for save/load
    private static final String SAVE_FILE = "book_snapshot.dat";
    
    // Color scheme
    private static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Blue
    private static final Color SECONDARY_COLOR = new Color(52, 152, 219);    // Light Blue
    private static final Color ACCENT_COLOR = new Color(230, 126, 34);       // Orange
    private static final Color SUCCESS_COLOR = new Color(39, 174, 96);       // Green
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);  // Light Gray
    private static final Color TEXT_COLOR = new Color(44, 62, 80);           // Dark Gray
    
    /**
     * Constructor - Sets up GUI components and layout
     */
    public LibraryFrame() {
        // Set frame properties
        setTitle("📚 Digital Library Book Snapshot System");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setBackground(BACKGROUND_COLOR);
        
        // Initialize clone manager
        cloneManager = new CloneManager();
        
        // Create layout
        setLayout(new BorderLayout(10, 10));
        
        // Add title panel at top
        Panel titlePanel = createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);
        
        // Create input panel
        Panel inputPanel = createInputPanel();
        add(inputPanel, BorderLayout.NORTH);
        
        // Create button panel
        Panel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.CENTER);
        
        // Create output area
        Panel outputPanel = createOutputPanel();
        add(outputPanel, BorderLayout.SOUTH);
        
        // Handle window close
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                System.exit(0);
            }
        });
        
        setVisible(true);
    }
    
    /**
     * Creates an attractive title panel at the top
     */
    private Panel createTitlePanel() {
        Panel panel = new Panel();
        panel.setBackground(PRIMARY_COLOR);
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(0, 80));
        
        Label titleLabel = new Label("📚 Digital Library Book Snapshot System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        Label subtitleLabel = new Label("Manage Book Versions with Cloning & Serialization");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        subtitleLabel.setForeground(Color.WHITE);
        
        Panel textPanel = new Panel(new GridLayout(2, 1));
        textPanel.setBackground(PRIMARY_COLOR);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        panel.add(textPanel, BorderLayout.CENTER);
        return panel;
    }
    
    /**
     * Creates the output panel with styled text area
     */
    private Panel createOutputPanel() {
        Panel panel = new Panel(new BorderLayout(5, 5));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setPreferredSize(new Dimension(0, 250));
        
        // Create header panel for output
        Panel headerPanel = new Panel(new BorderLayout());
        headerPanel.setBackground(SECONDARY_COLOR);
        
        Label outputLabel = new Label("📋 Output Console");
        outputLabel.setFont(new Font("Arial", Font.BOLD, 14));
        outputLabel.setForeground(Color.WHITE);
        headerPanel.add(outputLabel, BorderLayout.WEST);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Create output area
        outputArea = new TextArea("Welcome to Digital Library Book Snapshot System!\n\n", 12, 60, TextArea.SCROLLBARS_BOTH);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Courier New", Font.PLAIN, 11));
        outputArea.setBackground(Color.WHITE);
        outputArea.setForeground(TEXT_COLOR);
        
        panel.add(outputArea, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Creates the input panel with styled text fields
     */
    private Panel createInputPanel() {
        Panel mainPanel = new Panel(new BorderLayout(10, 10));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setPreferredSize(new Dimension(0, 120));
        
        // Header for input section
        Panel headerPanel = new Panel();
        headerPanel.setBackground(SECONDARY_COLOR);
        Label inputLabel = new Label("📖 Book Information");
        inputLabel.setFont(new Font("Arial", Font.BOLD, 14));
        inputLabel.setForeground(Color.WHITE);
        headerPanel.add(inputLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Input fields panel
        Panel fieldsPanel = new Panel(new GridLayout(2, 4, 8, 8));
        fieldsPanel.setBackground(BACKGROUND_COLOR);
        fieldsPanel.setPreferredSize(new Dimension(0, 100));
        
        // Title field
        addFormField(fieldsPanel, "📕 Title:", titleField = new TextField(20));
        
        // Price field
        addFormField(fieldsPanel, "💰 Price:", priceField = new TextField(15));
        
        // Author name field
        addFormField(fieldsPanel, "✍️ Author Name:", authorNameField = new TextField(20));
        
        // Email field
        addFormField(fieldsPanel, "📧 Email:", emailField = new TextField(25));
        
        mainPanel.add(fieldsPanel, BorderLayout.CENTER);
        return mainPanel;
    }
    
    /**
     * Helper method to add a form field with label
     */
    private void addFormField(Panel panel, String labelText, TextField field) {
        Label label = new Label(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 11));
        panel.add(label);
        panel.add(field);
    }
    
    /**
     * Creates the button panel with organized sections
     */
    private Panel createButtonPanel() {
        Panel mainPanel = new Panel(new GridLayout(4, 1, 5, 5));
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        // Section 1: Book Creation
        Panel section1 = createButtonSection("1️⃣ Create & Snapshot", new String[]{"Create Book", "Snapshot (Shallow)", "Snapshot (Deep)"});
        mainPanel.add(section1);
        
        // Section 2: Modifications
        Panel section2 = createButtonSection("2️⃣ Modify & Compare", new String[]{"Modify Author", "Compare", "Clear Output"});
        mainPanel.add(section2);
        
        // Section 3: File Operations
        Panel section3 = createButtonSection("3️⃣ Save & Load", new String[]{"Save Version", "Load Version"});
        mainPanel.add(section3);
        
        return mainPanel;
    }
    
    /**
     * Helper method to create organized button sections
     */
    private Panel createButtonSection(String sectionTitle, String[] buttonLabels) {
        Panel sectionPanel = new Panel(new BorderLayout(5, 5));
        sectionPanel.setBackground(BACKGROUND_COLOR);
        
        // Section header
        Panel headerPanel = new Panel();
        headerPanel.setBackground(ACCENT_COLOR);
        Label headerLabel = new Label(sectionTitle);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 12));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        sectionPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Buttons panel
        Panel buttonsPanel = new Panel(new GridLayout(1, buttonLabels.length, 5, 0));
        buttonsPanel.setBackground(BACKGROUND_COLOR);
        
        for (String label : buttonLabels) {
            Button btn = createStyledButton(label);
            buttonsPanel.add(btn);
        }
        
        sectionPanel.add(buttonsPanel, BorderLayout.CENTER);
        return sectionPanel;
    }
    
    /**
     * Creates a styled button with colors and font
     */
    private Button createStyledButton(String label) {
        Button btn = new Button(label);
        btn.setFont(new Font("Arial", Font.BOLD, 11));
        btn.setBackground(PRIMARY_COLOR);
        btn.setForeground(Color.WHITE);
        btn.addActionListener(this);
        
        // Store reference based on label
        switch (label) {
            case "Create Book":
                createButton = btn;
                break;
            case "Snapshot (Shallow)":
                shallowSnapshotButton = btn;
                break;
            case "Snapshot (Deep)":
                deepSnapshotButton = btn;
                break;
            case "Modify Author":
                modifyAuthorButton = btn;
                break;
            case "Save Version":
                saveButton = btn;
                break;
            case "Load Version":
                loadButton = btn;
                break;
            case "Compare":
                compareButton = btn;
                break;
            case "Clear Output":
                clearButton = btn;
                break;
        }
        
        return btn;
    }
    
    /**
     * Validates book input data
     * 
     * VALIDATION RULES:
     * - Title: Cannot be empty
     * - Price: Must be non-negative
     * - Author name: Cannot be empty
     * - Email: Can be empty (not validated)
     * 
     * EXCEPTION HANDLING:
     * - Throws InvalidBookException if validation fails
     * - Custom exception provides clear error messages
     * 
     * @param title Book title
     * @param price Book price
     * @param authorName Author name
     * @throws InvalidBookException if validation fails
     */
    private void validateBookData(String title, double price, String authorName) throws InvalidBookException {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidBookException("Error: Book title cannot be empty!");
        }
        if (price < 0) {
            throw new InvalidBookException("Error: Book price cannot be negative!");
        }
        if (authorName == null || authorName.trim().isEmpty()) {
            throw new InvalidBookException("Error: Author name cannot be empty!");
        }
    }
    
    /**
     * Parses double input with error handling
     */
    private double parseDouble(String value, String fieldName) throws InvalidBookException {
        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            throw new InvalidBookException("Error: " + fieldName + " must be a valid number!");
        }
    }
    
    /**
     * Handles action events from buttons
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        if (command.equals("Create Book")) {
            handleCreateBook();
        } else if (command.equals("Snapshot (Shallow)")) {
            handleShallowSnapshot();
        } else if (command.equals("Snapshot (Deep)")) {
            handleDeepSnapshot();
        } else if (command.equals("Modify Author")) {
            handleModifyAuthor();
        } else if (command.equals("Save Version")) {
            handleSaveBook();
        } else if (command.equals("Load Version")) {
            handleLoadBook();
        } else if (command.equals("Compare")) {
            handleCompare();
        } else if (command.equals("Clear Output")) {
            outputArea.setText("");
        }
    }
    
    /**
     * Creates a new book from input fields
     */
    private void handleCreateBook() {
        try {
            String title = titleField.getText();
            double price = parseDouble(priceField.getText(), "Price");
            String authorName = authorNameField.getText();
            String email = emailField.getText();
            
            // Validate data
            validateBookData(title, price, authorName);
            
            // Create author and book
            Author author = new Author(authorName, email);
            currentBook = new Book(title, price, author);
            cloneManager.setOriginalBook(currentBook);
            
            // Clear previous snapshots
            shallowSnapshot = null;
            deepSnapshot = null;
            
            append("════════════════════════════════════════");
            append("✓ 📚 BOOK CREATED SUCCESSFULLY!");
            append("════════════════════════════════════════");
            append("Title:        " + currentBook.getTitle());
            append("Price:        $" + String.format("%.2f", currentBook.getPrice()));
            append("Author:       " + currentBook.getAuthor().getName());
            append("Email:        " + currentBook.getAuthor().getEmail());
            append("════════════════════════════════════════");
            append("Next: Take snapshots to compare cloning behavior");
            append("");
            
        } catch (InvalidBookException e) {
            append("❌ ERROR: " + e.getMessage());
            append("");
        }
    }
    
    /**
     * Creates a shallow snapshot of the book.
     * 
     * SHALLOW SNAPSHOT:
     * - Uses Book.shallowClone()
     * - Creates new Book object
     * - SHARES author reference with original
     * - Modifying author affects both books
     * 
     * DEMONSTRATION:
     * - Shows object identity (memory address)
     * - Proves author reference is shared
     */
    private void handleShallowSnapshot() {
        if (currentBook == null) {
            append("❌ ERROR: No book created yet!");
            return;
        }
        
        try {
            // Create shallow snapshot
            shallowSnapshot = cloneManager.createShallowSnapshot();
            
            append("────────────────────────────────────────");
            append("✓ 📸 SHALLOW SNAPSHOT CREATED!");
            append("────────────────────────────────────────");
            append("Original Book ID:         " + System.identityHashCode(currentBook));
            append("Snapshot Book ID:         " + System.identityHashCode(shallowSnapshot));
            append("Books are different?      " + (currentBook != shallowSnapshot));
            append("");
            append("Original Author ID:       " + System.identityHashCode(currentBook.getAuthor()));
            append("Snapshot Author ID:       " + System.identityHashCode(shallowSnapshot.getAuthor()));
            append("Same Author Object?       " + (currentBook.getAuthor() == shallowSnapshot.getAuthor()));
            append("────────────────────────────────────────");
            append("⚠️  SHALLOW CLONE: Both reference SAME author");
            append("Modifying author will affect BOTH books!");
            append("");
            
        } catch (CloneNotSupportedException e) {
            append("❌ ERROR: Cloning not supported - " + e.getMessage());
        }
    }
    
    /**
     * Creates a deep snapshot of the book.
     * 
     * DEEP SNAPSHOT:
     * - Uses Book.deepClone()
     * - Creates new Book object
     * - INDEPENDENT author copy
     * - Modifying author doesn't affect original
     * 
     * COVARIANT RETURN TYPE:
     * - deepClone() returns Book (not Object)
     * - No casting needed!
     * - Type-safe programming
     * 
     * DEMONSTRATION:
     * - Shows object identity (memory address)
     * - Proves author is independently copied
     */
    private void handleDeepSnapshot() {
        if (currentBook == null) {
            append("❌ ERROR: No book created yet!");
            return;
        }
        
        try {
            // Create deep snapshot (covariant return type - no casting needed!)
            deepSnapshot = cloneManager.createDeepSnapshot();
            
            append("────────────────────────────────────────");
            append("✓ 📸 DEEP SNAPSHOT CREATED!");
            append("────────────────────────────────────────");
            append("Original Book ID:         " + System.identityHashCode(currentBook));
            append("Snapshot Book ID:         " + System.identityHashCode(deepSnapshot));
            append("Books are different?      " + (currentBook != deepSnapshot));
            append("");
            append("Original Author ID:       " + System.identityHashCode(currentBook.getAuthor()));
            append("Snapshot Author ID:       " + System.identityHashCode(deepSnapshot.getAuthor()));
            append("Same Author Object?       " + (currentBook.getAuthor() == deepSnapshot.getAuthor()));
            append("────────────────────────────────────────");
            append("✓ DEEP CLONE: Separate independent author");
            append("Modifying author will NOT affect original!");
            append("(Using Covariant Return Type - No casting!)");
            append("");
            
        } catch (CloneNotSupportedException e) {
            append("❌ ERROR: Cloning not supported - " + e.getMessage());
        }
    }
    
    /**
     * Modifies author in snapshots to demonstrate shallow vs deep cloning
     */
    private void handleModifyAuthor() {
        if (shallowSnapshot == null && deepSnapshot == null) {
            append("❌ ERROR: No snapshots created yet!");
            append("Create snapshots first using the snapshot buttons.");
            return;
        }
        
        append("╔════════════════════════════════════════╗");
        append("║ AUTHOR MODIFICATION DEMONSTRATION     ║");
        append("╚════════════════════════════════════════╝");
        append("Original Author Before: " + currentBook.getAuthor());
        
        if (shallowSnapshot != null) {
            append("");
            append("▼ SHALLOW SNAPSHOT TEST");
            append("─ Shallow Author Before: " + shallowSnapshot.getAuthor());
            
            // Modify shallow snapshot's author
            shallowSnapshot.getAuthor().setName("Modified-by-ShallowClone");
            
            append("─ Shallow Author After:  " + shallowSnapshot.getAuthor());
            append("─ Original Author After: " + currentBook.getAuthor());
            append("⚠️  PROBLEM FOUND:");
            append("   Original CHANGED because author is SHARED!");
        }
        
        if (deepSnapshot != null) {
            // Reset original author for fair comparison
            if (shallowSnapshot != null && currentBook.getAuthor().getName().contains("Modified")) {
                currentBook.getAuthor().setName(authorNameField.getText());
            }
            
            append("");
            append("▼ DEEP SNAPSHOT TEST");
            append("─ Deep Author Before:    " + deepSnapshot.getAuthor());
            
            // Modify deep snapshot's author
            deepSnapshot.getAuthor().setName("Modified-by-DeepClone");
            
            append("─ Deep Author After:     " + deepSnapshot.getAuthor());
            append("─ Original Author After: " + currentBook.getAuthor());
            append("✓ SOLUTION WORKS:");
            append("   Original UNCHANGED - author is INDEPENDENT!");
        }
        
        append("╚════════════════════════════════════════╝");
        append("");
    }
    
    /**
     * Saves current book to file using serialization
     */
    private void handleSaveBook() {
        if (currentBook == null) {
            append("❌ ERROR: No book to save!");
            return;
        }
        
        try {
            FileManager.saveBook(currentBook, SAVE_FILE);
            append("╔════════════════════════════════════════╗");
            append("║ ✓ BOOK SAVED VIA SERIALIZATION        ║");
            append("╚════════════════════════════════════════╝");
            append("File:         " + SAVE_FILE);
            append("Title:        " + currentBook.getTitle());
            append("Price:        $" + String.format("%.2f", currentBook.getPrice()));
            append("Author:       " + currentBook.getAuthor().getName());
            append("Email:        " + currentBook.getAuthor().getEmail());
            append("File Size:    " + FileManager.getFileSize(SAVE_FILE) + " bytes");
            append("════════════════════════════════════════");
            append("");
            
        } catch (IOException e) {
            append("❌ ERROR: Failed to save book - " + e.getMessage());
        }
    }
    
    /**
     * Loads book from file using deserialization
     */
    private void handleLoadBook() {
        try {
            if (!FileManager.fileExists(SAVE_FILE)) {
                append("❌ ERROR: Save file not found!");
                append("Save a book first using 'Save Version' button.");
                return;
            }
            
            currentBook = FileManager.loadBook(SAVE_FILE);
            cloneManager.setOriginalBook(currentBook);
            shallowSnapshot = null;
            deepSnapshot = null;
            
            append("╔════════════════════════════════════════╗");
            append("║ ✓ BOOK LOADED VIA DESERIALIZATION     ║");
            append("╚════════════════════════════════════════╝");
            append("File:         " + SAVE_FILE);
            append("Title:        " + currentBook.getTitle());
            append("Price:        $" + String.format("%.2f", currentBook.getPrice()));
            append("Author:       " + currentBook.getAuthor().getName());
            append("Email:        " + currentBook.getAuthor().getEmail());
            append("════════════════════════════════════════");
            append("Object State Fully Restored!");
            append("");
            
        } catch (IOException e) {
            append("❌ ERROR: IO exception - " + e.getMessage());
        } catch (ClassNotFoundException e) {
            append("❌ ERROR: Book class not found - " + e.getMessage());
        }
    }
    
    /**
     * Compares original book with snapshots
     */
    private void handleCompare() {
        if (currentBook == null) {
            append("❌ ERROR: No book to compare!");
            return;
        }
        
        append("╔════════════════════════════════════════╗");
        append("║ CLONE ANALYSIS & COMPARISON           ║");
        append("╚════════════════════════════════════════╝");
        
        if (shallowSnapshot != null) {
            append("");
            append("▼ SHALLOW SNAPSHOT ANALYSIS:");
            append("─ " + cloneManager.compareWithOriginal(shallowSnapshot).replace("\n", "\n─ "));
        } else {
            append("");
            append("▼ SHALLOW SNAPSHOT:");
            append("  (Not created yet)");
        }
        
        if (deepSnapshot != null) {
            append("");
            append("▼ DEEP SNAPSHOT ANALYSIS:");
            append("─ " + cloneManager.compareWithOriginal(deepSnapshot).replace("\n", "\n─ "));
        } else {
            append("");
            append("▼ DEEP SNAPSHOT:");
            append("  (Not created yet)");
        }
        
        append("");
        append("Total Snapshots: " + cloneManager.getSnapshotCount());
        append("╚════════════════════════════════════════╝");
        append("");
    }
    
    /**
     * Appends text to output area with newline
     */
    private void append(String text) {
        outputArea.append(text + "\n");
    }
}
