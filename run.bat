@echo off
cd /d "%~dp0"

set "JDK=C:\Program Files\Eclipse Adoptium\jdk-25.0.3.9-hotspot\bin"
set "JAVAC=javac"
set "JAVA=java"

where javac >nul 2>nul
if errorlevel 1 (
    if exist "%JDK%\javac.exe" (
        set "JAVAC=%JDK%\javac.exe"
        set "JAVA=%JDK%\java.exe"
    ) else (
        echo JDK not found. Install JDK and try again.
        pause
        exit /b 1
    )
)

if not exist out mkdir out

"%JAVAC%" -encoding UTF-8 -d out src\main\java\minesweeper\*.java
if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)

xcopy /E /I /Y src\main\resources out >nul

"%JAVA%" -cp out minesweeper.MinesweeperApp
