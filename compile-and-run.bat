@echo off
chcp 65001 >nul
echo Starting JavaFX Web Browser compilation and execution...

REM Check Java version
java -version
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

REM Create output directory
if not exist "out" mkdir out

echo Compiling Java source files...

REM Set classpath with JavaFX libraries and Jackson libraries
set JAVAFX_LIBS=lib\javafx.base.jar;lib\javafx.controls.jar;lib\javafx.fxml.jar;lib\javafx.graphics.jar;lib\javafx.web.jar;lib\javafx.media.jar;lib\javafx.swing.jar;lib\javafx-swt.jar
set JACKSON_LIBS=lib\jackson-core-2.17.0.jar;lib\jackson-databind-2.17.0.jar;lib\jackson-annotations-2.17.0.jar;lib\jackson-datatype-jsr310-2.17.0.jar
set CLASSPATH=%JAVAFX_LIBS%;%JACKSON_LIBS%

REM Check if Jackson libraries exist, if not suggest download
if not exist "lib\jackson-core-2.17.0.jar" (
    echo Jackson libraries not found!
    echo Please run download-jackson.bat to download required libraries
    echo Or use Maven: mvn dependency:copy-dependencies -DoutputDirectory=lib
    pause
    exit /b 1
)

REM Compile with proper classpath
javac -encoding UTF-8 -d out -cp "%CLASSPATH%" src\main\java\com\browser\*.java src\main\java\com\browser\ui\*.java src\main\java\com\browser\model\*.java src\main\java\com\browser\util\*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    echo Note: This project requires JavaFX libraries and Jackson JSON library.
    echo JavaFX libraries found in lib directory.
    echo Please use Maven to download Jackson dependencies:
    echo   mvn dependency:copy-dependencies -DoutputDirectory=lib
    pause
    exit /b 1
)

echo Compilation successful!
echo Starting JavaFX Web Browser...

REM Run with proper module path and classpath
java --module-path "lib" --add-modules javafx.controls,javafx.fxml,javafx.web --add-exports javafx.graphics/com.sun.javafx.util=ALL-UNNAMED -cp "out;%CLASSPATH%" com.browser.WebBrowserApp

if %errorlevel% neq 0 (
    echo Application failed to start.
    echo Please ensure all dependencies are properly configured.
)

pause