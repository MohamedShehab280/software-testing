@echo off
title SE2 Week 5 - Practice API   (keep this window open)
cd /d "%~dp0"

where java >nul 2>nul
if errorlevel 1 (
    echo.
    echo   Java was not found on this machine.
    echo   Install a JDK 11 or newer, then run this file again.
    echo.
    pause
    exit /b 1
)

if not exist "practice-api.jar" (
    echo.
    echo   practice-api.jar is not in this folder.
    echo.
    pause
    exit /b 1
)

set PORT=8080
if not "%~1"=="" set PORT=%~1

echo.
echo   Starting on port %PORT% ...
echo   Leave this window open for the whole session.
echo   Press Ctrl+C to stop.
echo.

start "" http://localhost:%PORT%
java -jar practice-api.jar --port %PORT%

echo.
echo   The server has stopped.
pause
