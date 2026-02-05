# OS Simulator Dashboard

## Overview

**OS Simulator** is a comprehensive educational project designed to simulate the core functions of an Operating System. Built entirely in Java using Swing for the graphical user interface, this dashboard visualizes complete OS concepts including Process Scheduling, Memory Paging, I/O Management, and Inter-Process Communication (IPC).

## Features

### 1. Main Dashboard

- **Central Hub**: A professional 2x3 grid layout providing quick access to all subsystems.
- **Visuals**: Features a "OS Simulator" header and a polished, touch-friendly interface.

### 2. Process Management (`ProcessManager`)

- **Process Creation**: Create simulated processes with specific IDs, execution times, and priorities.
- **Scheduling Algorithms**: Simulate different CPU scheduling strategies:
  - **FCFS** (First-Come, First-Served)
  - **SJF** (Shortest Job First)
  - **Priority Scheduling**
- **IPC (Inter-Process Communication)**: Simulate message passing between processes.
- **Control**: Block, Wakeup, and Dispatch processes manually.

### 3. Memory Management (`MemoryManagement`)

- **Paging Simulation**: Visualize how memory pages are allocated to frames.
- **LRU Algorithm**: Implement and test the Least Recently Used (LRU) page replacement algorithm.
- **Reference Strings**: Input validation for page reference strings.

### 4. I/O Management (`IOManagement`)

- **Interactive Device Simulation**:
  - **Perform I/O**: Simulate a process entering a blocked state to wait for a device (e.g., Disk, Printer).
  - **Complete I/O**: Simulate an interrupt that wakes up the process (Ready state).
- **Device Status**: View the current simulated status of system peripherals.
- **Live Logs**: Real-time logging of all I/O events.

### 5. System Information & Settings

- **System Info**: Displays simulated kernel details (e.g., "Swing Microkernel", "1.0.0 Alpha").
- **Settings**:
  - **Themes**: Live switching between Light, Dark, and Blue themes.
  - **Language**: Simulated localization options.
  - **Options**: Toggle logging and hints.

## How to Run

### Prerequisites

- **Java Development Kit (JDK)**: Ensure Java is installed and set up in your system's PATH.
- **Terminal/Command Prompt**: You will run the project from here.

### Installation & Execution

1.  **Navigate to the project directory**:

    ```bash
    cd "c:\Users\Bs\Desktop\New folder (2)"
    ```

2.  **Compile the Code**:
    Run the java compiler command to build the project.

    ```bash
    javac OSDashboard.java
    ```

3.  **Run the Dashboard**:
    Launch the verified OS Simulator.
    ```bash
    java OSDashboard
    ```

## Project Structure

- **`OSDashboard.java`**: The single-file source code containing the entire simulation logic, UI components, and subsystems.
  - `PCB`: Inner class representing the Process Control Block.
  - `BackgroundPanel`: Helper class for theming support.
  - `StyledButtonUI`: Custom UI class for the professional look and feel.

## Developer

Developed as a high-fidelity Operating System project simulation.
