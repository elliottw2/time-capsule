# time-capsule
This java application lets users save messages for their future selves and choose when those messages are to be opened.

# The Problem
I initially had a problem with wanting to preserve thoughts, memories, or messages and revisit them at later dates. Time Capsule provides a simple way to create a message, choose an unlock date, and save it so it is available when the program is opened again.

# How it Works
When the program starts, it loads previously saved capsules from capsules.txt. The user can create a capsule by entering a title, message, and unlock date, or view already saved capsules.

Each capsule has an unlock date. Before that date, the capsule remains locked and the program displays a countdown in years, months, and days. Once the unlock date arrives, the capsule is available to view. When the user exits, the program saves the capsules to the local text file.

![Time Capsule System Diagram](docs/systemdiagram.png)

# Tech Stack
Programming Language: Java
Java date/time Classes: LocalDate and Period 
Data Structure: ArrayList
File Handling: FileReader, BufferedReader, FileWriter, PrintWriter, and IOException
Development environment: Visual Studio Code
Version control: Git and GitHub
Data storage: Local text file named capsules.txt

# SETUP
Requirements: 
- Java Development Kit (JDK) 21 or newer
- Git

## Clone the Repository
git clone https://github.com/elliottw2/time-capsule.git
cd time-capsule

## Compile the Java source files
javac -d out src/*.java

## Run the application
java -cp out TimeCapsule

the program runs in the terminal and displays a menu for creating, viewing, and exiting.

## Example
The following is an example of creating a capsule.

### Example input
Choose an option: 1
Enter title: Future Me
Enter message: Merry Christmas future me!
Enter unlock date (YYYY-MM-DD): 2026-12-25

### Example output
Title: Future Me
Unlock date: 2026-12-25
Status: Locked
Time remaining: 0 years, 0 months, 26 days

# Roadmap
- [x] Set up project in VS Code
- [x] Created Capsule class
- [x] Implemented capsule locking
- [x] Allow users to create capsules
- [x] Allow users to view capsules
- [x] Save capsules to a local file
- [x] Notify users when a capsule is ready
- [x] Display a countdown for locked capsules using Period library
- [x] DIsplay a countdown for locked capsules using Period library
- [x] Allow users to edit locked capsules before their unlock date

# Demo

https://www.youtube.com/watch?v=UbRHhSzNIoE