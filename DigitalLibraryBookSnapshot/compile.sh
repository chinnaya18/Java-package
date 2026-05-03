#!/bin/bash
# Compilation script for Digital Library Book Snapshot System
# This script compiles all Java source files

echo ""
echo "=========================================="
echo "   Compiling Digital Library Book Snapshot"
echo "=========================================="
echo ""

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
echo "Compiling source files..."

javac -d bin -sourcepath src \
  src/com/digitallibrary/exception/InvalidBookException.java \
  src/com/digitallibrary/model/Author.java \
  src/com/digitallibrary/model/Book.java \
  src/com/digitallibrary/util/FileManager.java \
  src/com/digitallibrary/util/CloneManager.java \
  src/com/digitallibrary/gui/LibraryFrame.java \
  src/com/digitallibrary/app/MainApp.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo ""
    echo "=========================================="
    echo "    Compilation Successful!"
    echo "=========================================="
    echo ""
    echo "To run the application, execute:"
    echo "   java -cp bin com.digitallibrary.app.MainApp"
    echo ""
else
    echo ""
    echo "=========================================="
    echo "    Compilation Failed!"
    echo "=========================================="
    echo ""
fi
