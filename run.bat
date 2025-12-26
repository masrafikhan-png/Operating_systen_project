@echo off
REM Memory Management Simulator - Easy Launcher
REM This batch file compiles and runs the project

setlocal enabledelayedexpansion

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║        Memory Management Simulator - Launcher                 ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java is not installed or not in PATH!
    echo Please install Java Development Kit (JDK) first.
    pause
    exit /b 1
)

echo [*] Checking project files...
if not exist "src" (
    echo [ERROR] Source folder not found!
    pause
    exit /b 1
)

if not exist "src\com\memtrack\Main.java" (
    echo [ERROR] Main.java not found!
    pause
    exit /b 1
)

REM Create bin folder if it doesn't exist
if not exist "bin" (
    mkdir bin
    echo [*] Created bin folder
)

echo [*] Compiling project (this may take a moment)...
javac -d bin src\com\memtrack\*.java 2>error.log

if errorlevel 1 (
    echo [ERROR] Compilation failed!
    echo Showing errors:
    type error.log
    pause
    exit /b 1
)

echo [OK] Compilation successful!
echo [*] Starting Memory Management Simulator...
echo.

REM Run the program
java -cp bin com.memtrack.Main

echo.
echo ╔════════════════════════════════════════════════════════════════╗
echo ║              Thank you for using MemTrack!                    ║
echo ╚════════════════════════════════════════════════════════════════╝
echo.
pause

