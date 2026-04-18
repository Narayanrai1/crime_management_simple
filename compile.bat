@echo off
REM Compile script for Crime Record Management System
REM Windows batch file

echo ====================================================
echo  Compiling Crime Record Management System
echo ====================================================

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Compile all Java files
echo Compiling Java files...
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/model/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/util/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/dao/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/service/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/ui/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/gui/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/Main.java

if %errorlevel% equ 0 (
    echo.
    echo ====================================================
    echo  Compilation successful!
    echo  Output directory: bin/
    echo ====================================================
    echo.
    echo To run the application, execute:
    echo   run.bat
    echo.
) else (
    echo.
    echo ====================================================
    echo  Compilation failed!
    echo ====================================================
    echo Please check for errors above.
    echo.
)

pause
