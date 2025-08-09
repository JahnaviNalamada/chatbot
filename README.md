# Multithreaded Chat Application

This project is a multithreaded chat application that allows real-time communication between multiple clients via a centralized server using sockets and the TCP/IP protocol. 

## Features

- **Real-time Communication**: Clients can send and receive messages instantly.
- **User Join/Leave Alerts**: The server notifies all clients when a user joins or leaves the chat.
- **Public Chat**: All messages are broadcasted to all connected clients.
- **Command-Line Interface**: The application is operated through a simple command-line interface.

## Project Structure

```
multithreaded-chat-app
├── src
│   ├── server
│   │   ├── ChatServer.java
│   │   ├── ClientHandler.java
│   │   └── ServerMain.java
│   ├── client
│   │   ├── ChatClient.java
│   │   └── ClientMain.java
│   └── common
│       └── Message.java
├── README.md
```

## Setup Instructions

1. **Clone the Repository**: 
   ```
   git clone <repository-url>
   cd multithreaded-chat-app
   ```

2. **Compile the Code**: 
   Navigate to the `src` directory and compile the Java files:
   ```
   cd src
   javac server/*.java client/*.java common/*.java
   ```

3. **Run the Server**: 
   Start the chat server by running:
   ```
   java server.ServerMain
   ```

4. **Run the Client**: 
   In a new terminal, start the chat client:
   ```
   java client.ClientMain
   ```

## Usage

- Once the server is running, multiple clients can connect to it.
- Clients can send messages to the chat, and all connected clients will receive the messages.
- Users will be notified when someone joins or leaves the chat.

## Requirements

- Java Development Kit (JDK) 8 or higher
- Basic knowledge of command-line operations

## Acknowledgments

This project is a simple implementation of a multithreaded chat application using Java sockets and TCP/IP protocol. It serves as a learning tool for understanding client-server architecture and multithreading in Java.