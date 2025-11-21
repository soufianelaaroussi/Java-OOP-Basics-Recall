@echo off
REM Compilation script for Java OOP Basics project

echo Compiling Java OOP Basics Project...
echo.

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Find all Java files and compile them
dir /s /B src\main\java\*.java > sources.txt
javac -d bin @sources.txt

if %errorlevel% equ 0 (
    echo.
    echo ✓ Compilation successful!
    echo.
    echo To run the program:
    echo java -cp bin com.basics.Main
    del sources.txt
) else (
    echo.
    echo ✗ Compilation failed!
    del sources.txt
    exit /b 1
)
