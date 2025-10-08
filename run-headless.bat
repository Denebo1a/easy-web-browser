@echo off
REM JavaFX Web Browser - Headless Mode for Testing
REM This script runs the browser in headless mode to test application logic

echo Starting JavaFX Web Browser in headless mode...

REM Check Java version
java -version
if %errorlevel% neq 0 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

REM Set JavaFX library path
set JAVAFX_LIBS=lib\javafx.base.jar;lib\javafx.controls.jar;lib\javafx.fxml.jar;lib\javafx.graphics.jar;lib\javafx.media.jar;lib\javafx.swing.jar;lib\javafx.web.jar

REM Set Jackson library path
set JACKSON_LIBS=lib\jackson-core-2.17.0.jar;lib\jackson-databind-2.17.0.jar;lib\jackson-annotations-2.17.0.jar;lib\jackson-datatype-jsr310-2.17.0.jar

REM Set complete classpath
set CLASSPATH=%JAVAFX_LIBS%;%JACKSON_LIBS%

REM Check if compiled classes exist
if not exist "out\com\browser\WebBrowserApp.class" (
    echo Compiling Java source files...
    javac -encoding UTF-8 -d out -cp "%CLASSPATH%" src\main\java\com\browser\*.java src\main\java\com\browser\ui\*.java src\main\java\com\browser\model\*.java src\main\java\com\browser\util\*.java
    
    if %errorlevel% neq 0 (
        echo Compilation failed. Please check the error messages above.
        pause
        exit /b 1
    )
    echo Compilation successful!
)

echo Testing application in headless mode...

REM Run in headless mode with minimal graphics requirements
java ^
    --module-path "lib" ^
    --add-modules javafx.controls,javafx.fxml,javafx.web ^
    --add-exports javafx.graphics/com.sun.javafx.util=ALL-UNNAMED ^
    --add-exports javafx.graphics/com.sun.javafx.tk=ALL-UNNAMED ^
    --add-exports javafx.base/com.sun.javafx.reflect=ALL-UNNAMED ^
    -Djava.awt.headless=true ^
    -Dtestfx.robot=glass ^
    -Dtestfx.headless=true ^
    -Dprism.order=sw ^
    -Dprism.allowhidpi=false ^
    -Dprism.vsync=false ^
    -Dglass.platform=Monocle ^
    -Dmonocle.platform=Headless ^
    -cp "out;%CLASSPATH%" ^
    com.browser.WebBrowserApp

echo Headless test completed.
pause