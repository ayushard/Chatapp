# Chat App Complete

A simple desktop chat application built as a first semester Java OOP project.

This project was mainly created to get familiar with Java, object-oriented programming, Swing-based desktop UI development, socket programming, and basic database integration. It is a learning project rather than a production-ready application.

## Project Overview

The application includes:

- A Java Swing client UI
- A socket-based Java server
- Login and registration flow
- Public chat
- Private messaging
- Group chat
- MySQL-based storage for users and messages

## Tech Stack

- Java
- Java Swing
- Java Sockets
- Multithreading
- JDBC
- MySQL

## Project Structure

```text
chatapp_complete/
├── bin/     Compiled class files
├── lib/     External libraries
└── src/
    ├── client/   Swing client application
    └── server/   Socket server and database logic
```

## How It Works

- The server starts on port `5000`
- Clients connect through the Swing GUI
- User credentials are checked against MySQL
- Messages are exchanged over sockets
- Private and group chat messages are stored in the database

## Requirements

- Java 21 or compatible JDK
- MySQL Server
- MySQL JDBC Connector

The project already includes the JDBC driver in:

```text
lib/mysql-connector-j-9.5.0.jar
```

## Database Setup

Create a MySQL database named `chatapp` and run:

```sql
CREATE DATABASE chatapp;
USE chatapp;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL
);

CREATE TABLE messages (
  id INT AUTO_INCREMENT PRIMARY KEY,
  sender VARCHAR(255) NOT NULL,
  receiver VARCHAR(255) NULL,
  groupname VARCHAR(255) NULL,
  message TEXT NOT NULL,
  timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Configuration

Database connection settings are currently defined in `src/server/DatabaseConnection.java`.

Default values used in this project:

- Host: `localhost`
- Port: `3306`
- Database: `chatapp`
- Username: `root`
- Password: `admin`

Update them in the source file if your local MySQL setup is different.

## Compile

From the project folder:

```powershell
cd C:\Users\AYUSH\Desktop\chatapp_complete
javac -cp "lib\mysql-connector-j-9.5.0.jar" -d bin src\server\*.java src\client\*.java
```

## Run

Start the server first:

```powershell
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" server.ChatServer
```

Then start the client in another terminal:

```powershell
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" client.ChatClientGUI
```

You can launch multiple client windows to test chatting between users.

## Notes

- This was an academic learning project for practicing Java OOP concepts.
- The focus was on learning core concepts, not on production-grade architecture or security.
- Passwords are stored in plain text in the current version, which is not suitable for real-world use.

## Learning Goals

This project helped me practice:

- Classes and objects in Java
- OOP design
- GUI building with Swing
- Client-server communication
- Threads and concurrency
- Database connectivity using JDBC

## Future Improvements

- Hash passwords securely
- Improve registration and validation flow
- Add better error handling
- Improve UI/UX
- Add build automation with Maven or Gradle
- Add message history for public chat

## Author

Created as a first semester Java OOP project for learning and practice.
