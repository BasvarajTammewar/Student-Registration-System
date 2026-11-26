@echo off
echo =======================================================
echo   Student Registration System - Desktop Application
echo =======================================================
echo.

:: Detect Java executable
set "JAVA_CMD="

if exist "C:\Program Files\Java\jdk-26.0.2\bin\java.exe" (
    set "JAVA_CMD=C:\Program Files\Java\jdk-26.0.2\bin\java.exe"
) else (
    for /d %%D in ("C:\Program Files\Java\jdk*") do (
        if exist "%%D\bin\java.exe" set "JAVA_CMD=%%D\bin\java.exe"
    )
)

if "%JAVA_CMD%"=="" (
    set "JAVA_CMD=java"
)

echo Using Java: "%JAVA_CMD%"
echo Launching GUI...
echo.

cd /d "%~dp0src"
start "" "%JAVA_CMD%" Main

exit /b 0
