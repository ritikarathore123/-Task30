# Java Swing To-Do App

## Overview
This is a **simple graphical To-Do List application** built using **Java Swing**.  
It allows users to **add tasks**, **view them**, and **delete selected tasks** from the list.

---

## Features
- Add new tasks using a text input field.
- Display all tasks in a scrollable list.
- Delete selected tasks from the list.
- Simple, user-friendly GUI.

---

## Tools Used
- Java
- Swing (built-in GUI library)
- IntelliJ IDEA Community Edition / Eclipse

---

## How It Works
1. **Main Window (JFrame)**  
   - Displays a text field to enter tasks and buttons to add or delete tasks.

2. **Components**
   - `JTextField` → Input for task.  
   - `JButton` → Add Task / Delete Selected.  
   - `JList` → Displays all tasks.  
   - `JScrollPane` → Scrollable view for tasks list.

3. **Event Handling**
   - **Add Button** → Adds task from `JTextField` to `JList`.  
   - **Delete Button** → Deletes the selected task from `JList`.  

---

## How to Run
1. Open your IDE or terminal in the project directory.
2. Create file: `ToDoApp.java`.
3. Compile the Java program:
    ```bash
    javac ToDoApp.java
    ```
4. Run the program:
    ```bash
    java ToDoApp
    ```
5. The GUI window will appear.  
   - Enter tasks in the text field → Click **Add Task**  
   - Select a task → Click **Delete Selected** to remove it.

---

## Files
- `ToDoApp.java` → Main Java Swing program (contains GUI and logic).  

---

## Sample Screenshot / Layout