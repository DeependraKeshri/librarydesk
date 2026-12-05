# Linux Essentials Practice

## Sample Log Generation
- `mkdir -p ~/practice/logs ~/practice/notes` — Creates the logs and notes directories.
- `cd ~/practice` — Moves into the practice directory.
- `: > logs/app.log` — Empties the log file.
- `levels=(INFO INFO INFO WARN ERROR); for i in $(seq 1 200); do echo "$(date '+%F %T') ${levels[$((RANDOM % 5))]} request $i handled" >> logs/app.log; done` — Generates 200 sample log entries.

## 1. Count All Lines and ERROR Lines
- `wc -l logs/app.log` — Counts all lines in the log file.
- `grep -c 'ERROR' logs/app.log` — Counts lines containing ERROR.

## 2. Count Each Log Level
- `awk '{print $3}' logs/app.log | sort | uniq -c` — Extracts log levels, sorts them, and counts occurrences of each level.

## 3. View and Monitor Logs
- `tail -n 10 logs/app.log` — Displays the last 10 lines.
- `tail -f logs/app.log` — Continuously monitors new log entries.
- `echo "$(date '+%F %T') INFO request 201 handled" >> logs/app.log` — Appends a test entry to verify live monitoring.

## 4. Find Log Files
- `find ~/practice -type f -name "*.log"` — Finds all .log files recursively under ~/practice.

## 5. File Permissions
- `touch private.txt` — Creates an empty private file.
- `chmod 600 private.txt` — Gives the owner read/write permissions only.
- `ls -l private.txt` — Displays file permissions.
- `chmod 755 script.sh` — Gives the owner full permissions and group/others read and execute permissions.

## 6. Background Processes
- `sleep 1000 &` — Starts a sleep process in the background.
- `ps -ef | grep '[s]leep 1000'` — Finds the running sleep process and its PID.
- `kill 1106` — Sends a termination signal to process 1106 (replace with the actual PID).
- `jobs` — Displays background jobs in the current shell.

## 7. Python HTTP Server
- `python3 -m http.server 8080 &` — Starts a Python HTTP server on port 8080 in the background.
- `ss -tulpn | grep 8080` — Checks whether port 8080 is listening.
- `curl http://localhost:8080` — Sends an HTTP request to the local server.
- `ps -ef | grep '[h]ttp.server'` — Finds the server process and its PID.
- `kill 1116` — Terminates the HTTP server (replace with the actual PID).

## 8. Environment Variables
- `export APP_ENV=dev` — Creates an environment variable for the current shell and its child processes.
- `echo $APP_ENV` — Prints the environment variable.
- `echo 'export APP_ENV=dev' >> ~/.bashrc` — Adds the variable to Bash startup configuration.
- `source ~/.bashrc` — Reloads the Bash configuration.
- `echo $APP_ENV` — Verifies the variable value.
- A variable exported in one terminal does not automatically appear in another independent terminal because each has its own shell environment.
