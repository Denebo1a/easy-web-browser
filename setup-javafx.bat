@echo off
chcp 65001 >nul
echo JavaFX 21 Setup Script
echo ======================
echo.

REM Create lib directory if it doesn't exist
if not exist "lib" mkdir lib

echo This script will help you set up JavaFX 21 for the web browser project.
echo.
echo Option 1: Download JavaFX SDK manually
echo ----------------------------------------
echo 1. Go to https://openjfx.io/
echo 2. Download JavaFX 21 SDK for Windows
echo 3. Extract the downloaded zip file
echo 4. Copy all JAR files from javafx-sdk-21\lib to this project's lib folder
echo.

echo Option 2: Use Maven to download dependencies
echo -------------------------------------------
echo If you have Maven installed, you can run:
echo   mvn dependency:copy-dependencies -DoutputDirectory=lib
echo.

echo Option 3: Use a JDK that includes JavaFX
echo ----------------------------------------
echo Some JDK distributions include JavaFX:
echo - Azul Zulu JDK with JavaFX
echo - BellSoft Liberica JDK Full
echo - Oracle JDK (commercial)
echo.

echo Current Java version:
java -version
echo.

echo After setting up JavaFX, you can run the browser with:
echo   compile-and-run.bat
echo.

pause