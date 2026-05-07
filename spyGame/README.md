#Spy Communication Game

A simple client-server spy game built in Java using TCP sockets.
The player acts as an agent who communicates with HQ, requests missions, makes decisions, and receives feedback based on those choices.

##How to run the game!
Start the server class first! 
Then Run the client class.
Enter an agent name.
Use the menu to request missions and choose actions.

##How it works
The client sends messages to the server using a custom protocol.
The server processes the message and responds accordingly.
The player receives a mission with two possible choices.
Each choice results in success or failure.
The player’s score is updated based on the outcome.

##Protocol
Messages follow this format: sender|receiver|type|content

##Technologies used
Java,
TCP sockets (Socket, ServerSocket),
Data streams (DataInputStream, DataOutputStream),
Enums for message handling,
Client-server architecture,

##Future improvements
Support for multiple clients.
More missions and variation.
Graphical user interface (GUI).
Timer-based missions.

##What I learned
How to build a client-server system using TCP sockets.
Designing and parsing a custom communication protocol.
Separating logic between client and server.
Handling user input and edge cases.
Structuring code using enums and classes.