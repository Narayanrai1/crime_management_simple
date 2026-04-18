@echo off
REM Run script for Crime Record Management System (GUI Edition)
REM Windows batch file

echo ====================================================
echo  Crime Record Management System - GUI Edition
echo ====================================================
echo.

REM Check if bin directory exists
if not exist bin (
    echo Error: Compiled classes not found!
    echo Please run compile.bat first.
    pause
    exit /b 1
)

REM Run the application (GUI)
echo Launching Swing GUI Application...
echo.
java -cp bin com.crimerecord.Main

echo.
echo ====================================================
echo  Application terminated.
echo ====================================================
