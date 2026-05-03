@echo off
REM Compilation script for Digital Library Book Snapshot System
REM This script compiles all Java source files

echo.
echo ==========================================
echo   Compiling Digital Library Book Snapshot
echo ==========================================
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile all Java files
echo Compiling source files...

javac -d bin -sourcepath src ^
  src/com/digitallibrary/exception/InvalidBookException.java ^
  src/com/digitallibrary/model/Author.java ^
  src/com/digitallibrary/model/Book.java ^
  src/com/digitallibrary/util/FileManager.java ^
  src/com/digitallibrary/util/CloneManager.java ^
  src/com/digitallibrary/gui/LibraryFrame.java ^
  src/com/digitallibrary/app/MainApp.java

REM Check if compilation was successful
if %ERRORLEVEL% EQU 0 (
    echo.
    echo ==========================================
    echo    Compilation Successful!
    echo ==========================================
    echo.
    echo To run the application, execute:
    echo   java -cp bin com.digitallibrary.app.MainApp
    echo.
) else (
    echo.
    echo ==========================================
    echo    Compilation Failed!
    echo ==========================================
    echo.
)

pause
