@echo off
echo =======================================================
echo   Student Registration System - Compiler Script
echo =======================================================
echo.

set "JAVAC_CMD="

if exist "C:\Program Files\Java\jdk-26.0.2\bin\javac.exe" (
    set "JAVAC_CMD=C:\Program Files\Java\jdk-26.0.2\bin\javac.exe"
) else (
    for /d %%D in ("C:\Program Files\Java\jdk*") do (
        if exist "%%D\bin\javac.exe" set "JAVAC_CMD=%%D\bin\javac.exe"
    )
)

if "%JAVAC_CMD%"=="" (
    set "JAVAC_CMD=javac"
)

echo Compiling Java source files...
cd /d "%~dp0src"
"%JAVAC_CMD%" -encoding UTF-8 *.java
if %ERRORLEVEL% EQU 0 (
    echo.
    echo [SUCCESS] Compilation successful! All .class files generated.
) else (
    echo.
    echo [ERROR] Compilation failed. Please check errors above.
)
pause
