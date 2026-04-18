@echo off
REM Spring Boot Web Application Runner
REM Crime Record Management System - Web Edition

echo ====================================================
echo  Crime Record Management System - Web Edition
echo ====================================================
echo.

REM Check if JAR exists
if not exist "target\crime-record-system-2.0-web.jar" (
    echo Error: JAR file not found!
    echo Please run: build-web.bat
    echo.
    pause
    exit /b 1
)

REM Run the application
echo Launching Spring Boot Web Application...
echo Opening: http://localhost:8080/
echo.
echo Press Ctrl+C to stop the server
echo.

java -jar target\crime-record-system-2.0-web.jar

pause
