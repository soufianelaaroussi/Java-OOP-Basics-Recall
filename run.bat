@echo off
REM Run script for Java OOP Basics project

echo Running Java OOP Basics Demo...
echo.

java -cp bin com.basics.Main

if %errorlevel% neq 0 (
    echo.
    echo ✗ Execution failed!
    echo Make sure you've compiled the project first with compile.bat
    exit /b 1
)
