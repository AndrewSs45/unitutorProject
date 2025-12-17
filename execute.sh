#!/bin/bash

# Script to execute Backend and Frontend in separate windows

# Get the current directory
BASE_DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"

echo "Starting Backend and Frontend servers..."
echo ""

# Start Backend Server in a new terminal window
echo "Launching Backend Server..."
if command -v gnome-terminal &> /dev/null; then
    gnome-terminal -- bash -c "cd '$BASE_DIR' && javac -encoding UTF-8 -d bin -sourcepath . -cp 'lib/mysql-connector-j-9.5.0.jar' config/DatabaseService.java service/*.java model/*.java BackendServer.java && java -cp 'bin:lib/mysql-connector-j-9.5.0.jar' BackendServer; bash"
elif command -v xterm &> /dev/null; then
    xterm -e "cd '$BASE_DIR' && javac -encoding UTF-8 -d bin -sourcepath . -cp 'lib/mysql-connector-j-9.5.0.jar' config/DatabaseService.java service/*.java model/*.java BackendServer.java && java -cp 'bin:lib/mysql-connector-j-9.5.0.jar' BackendServer" &
elif command -v open &> /dev/null; then
    # macOS
    open -a Terminal "$BASE_DIR"
    osascript -e "tell app \"Terminal\" to do script \"cd '$BASE_DIR' && javac -encoding UTF-8 -d bin -sourcepath . -cp 'lib/mysql-connector-j-9.5.0.jar' config/DatabaseService.java service/*.java model/*.java BackendServer.java && java -cp 'bin:lib/mysql-connector-j-9.5.0.jar' BackendServer\""
else
    echo "No suitable terminal emulator found. Starting Backend in background..."
    cd "$BASE_DIR"
    javac -encoding UTF-8 -d bin -sourcepath . -cp "lib/mysql-connector-j-9.5.0.jar" config/DatabaseService.java service/*.java model/*.java BackendServer.java
    java -cp "bin:lib/mysql-connector-j-9.5.0.jar" BackendServer &
fi

# Wait 3 seconds for backend to start
sleep 3

# Start Frontend in a new terminal window
echo "Launching Frontend Application..."
if command -v gnome-terminal &> /dev/null; then
    gnome-terminal -- bash -c "cd '$BASE_DIR/unitutor_Grupo2' && javac -encoding UTF-8 -d bin -sourcepath src src/unitutor/Main.java && java -cp bin unitutor.Main; bash"
elif command -v xterm &> /dev/null; then
    xterm -e "cd '$BASE_DIR/unitutor_Grupo2' && javac -encoding UTF-8 -d bin -sourcepath src src/unitutor/Main.java && java -cp bin unitutor.Main" &
elif command -v open &> /dev/null; then
    # macOS
    osascript -e "tell app \"Terminal\" to do script \"cd '$BASE_DIR/unitutor_Grupo2' && javac -encoding UTF-8 -d bin -sourcepath src src/unitutor/Main.java && java -cp bin unitutor.Main\""
else
    cd "$BASE_DIR/unitutor_Grupo2"
    javac -encoding UTF-8 -d bin -sourcepath src src/unitutor/Main.java
    java -cp bin unitutor.Main
fi

echo ""
echo "Backend and Frontend are starting in separate windows..."
echo "Backend window: Shows database connection and API server status on port 8080"
echo "Frontend window: Shows the application menus and interface"
