@echo off
REM Script to execute Backend and Frontend in separate windows

REM Get the current directory
set BASE_DIR=%~dp0

REM Start Backend Server in a new window
echo Starting Backend Server...
start cmd /k "cd /d "%BASE_DIR%" && javac -encoding UTF-8 -d bin -sourcepath . -cp "lib/mysql-connector-j-9.5.0.jar" config/DatabaseService.java service/*.java model/*.java BackendServer.java && java -cp "bin;lib/mysql-connector-j-9.5.0.jar" BackendServer"

REM Wait 3 seconds for backend to start
timeout /t 3 /nobreak

REM Start Frontend in a new window
echo Starting Frontend Application...
start cmd /k "cd /d "%BASE_DIR%unitutor_Grupo2" && javac -encoding UTF-8 -d bin -sourcepath src src\unitutor\Main.java && java -cp bin unitutor.Main"

echo.
echo Backend and Frontend are starting...
echo Backend window: Shows database connection and API server status on port 8080
echo Frontend window: Shows the application menus and interface
pause
