@echo off
chcp 65001 >nul
echo JavaFX Web Browser - JDK 21 Runner
echo ===================================
echo.

REM Check Java version
echo Checking Java version...
java -version 2>&1 | findstr "21\." >nul
if %errorlevel% neq 0 (
    echo Warning: This script is optimized for JDK 21
    echo Current Java version:
    java -version
    echo.
)

REM Set JavaFX module path
set JAVAFX_PATH=lib
if not exist "%JAVAFX_PATH%" (
    echo JavaFX libraries not found in lib directory
    echo Please run setup-javafx.bat first or install JavaFX manually
    pause
    exit /b 1
)

REM Set JVM arguments for JDK 21
set JVM_ARGS=--module-path %JAVAFX_PATH% --add-modules javafx.controls,javafx.fxml,javafx.web
set JVM_ARGS=%JVM_ARGS% --add-exports javafx.graphics/com.sun.javafx.util=ALL-UNNAMED
set JVM_ARGS=%JVM_ARGS% --add-exports javafx.base/com.sun.javafx.reflect=ALL-UNNAMED
set JVM_ARGS=%JVM_ARGS% --add-exports javafx.base/com.sun.javafx.beans=ALL-UNNAMED

echo Compiling project with Maven...
call mvn clean compile
if %errorlevel% neq 0 (
    echo Maven compilation failed!
    echo Please ensure Maven is installed and configured properly
    pause
    exit /b 1
)

echo Starting JavaFX Web Browser...
java %JVM_ARGS% -cp target/classes com.browser.WebBrowserApp

if %errorlevel% neq 0 (
    echo Application failed to start
    echo Please check the error messages above
)

pause