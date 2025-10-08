@echo off
chcp 65001 >nul
echo Downloading Jackson JSON libraries...
echo ====================================

REM Create lib directory if it doesn't exist
if not exist "lib" mkdir lib

echo Downloading Jackson Core...
curl -L -o "lib\jackson-core-2.17.0.jar" "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-core/2.17.0/jackson-core-2.17.0.jar"

echo Downloading Jackson Databind...
curl -L -o "lib\jackson-databind-2.17.0.jar" "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-databind/2.17.0/jackson-databind-2.17.0.jar"

echo Downloading Jackson Annotations...
curl -L -o "lib\jackson-annotations-2.17.0.jar" "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-annotations/2.17.0/jackson-annotations-2.17.0.jar"

echo Downloading Jackson JSR310 Module...
curl -L -o "lib\jackson-datatype-jsr310-2.17.0.jar" "https://repo1.maven.org/maven2/com/fasterxml/jackson/datatype/jackson-datatype-jsr310/2.17.0/jackson-datatype-jsr310-2.17.0.jar"

echo.
echo Jackson libraries downloaded successfully!
echo You can now run compile-and-run.bat to build and start the browser.
echo.

pause