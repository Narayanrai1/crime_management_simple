@echo off
REM Spring Boot Web Application Builder
REM Crime Record Management System - Web Edition

echo ====================================================
echo  Building Spring Boot Web Application
echo ====================================================
echo.
echo Checking for Maven...

where mvn >nul 2>nul
if %errorlevel% neq 0 (
    echo ERROR: Maven not found!
    echo Please install Maven from: https://maven.apache.org/
    echo Or use alternative build method.
    pause
    exit /b 1
)

echo Maven found. Building application...
echo.

cd /d "%~dp0"

REM Clean and package
call mvn clean package -DskipTests

if %errorlevel% equ 0 (
    echo.
    echo ====================================================
    echo  Build Successful!
    echo ====================================================
    echo.
    echo JAR file location: target/crime-record-system-2.0-web.jar
    echo.
    echo To run the application, execute:
    echo   run-web.bat
    echo.
) else (
    echo.
    echo ====================================================
    echo  Build Failed!
    echo ====================================================
    echo Please check errors above.
    echo.
)

pause
