@echo off
setlocal
if not exist "target\classes\com\javalogic\Main.class" (
    call build.bat
    if errorlevel 1 exit /b 1
)
echo Starting JavaLogic Studio...
java -cp target\classes com.javalogic.Main
endlocal
