@echo off
setlocal
echo Building JavaLogic Studio (Java 21 compatible)...
if not exist "target\classes" mkdir "target\classes"
if not exist "target\test-classes" mkdir "target\test-classes"

dir /s /B src\main\java\*.java > target\sources.txt
javac --release 21 -encoding UTF-8 -d target\classes @target\sources.txt
if errorlevel 1 (
    echo Build FAILED!
    exit /b 1
)

if exist "src\main\resources" (
    xcopy /E /I /Y /Q src\main\resources target\classes > nul
)

echo Build SUCCESS! Output in target\classes
endlocal
