# Process Scheduler - FCFS and SJF Implementation

This Java program implements two CPU scheduling algorithms:
- **FCFS (First Come First Serve)** - Non-preemptive scheduling where processes are executed in the order they arrive
- **SJF (Shortest Job First)** - Non-preemptive scheduling where the process with the shortest burst time is executed next

## Features

- Calculates **Waiting Time** for each process
- Calculates **Turnaround Time** for each process  
- Computes **Average Waiting Time** and **Average Turnaround Time**
- Displays results in a formatted table
- Supports processes with different arrival times

## Project Structure

```
src/main/java/org/example/
├── Main.java              # Entry point of the application
├── Process.java           # Process class with attributes (ID, arrival time, burst time)
└── ProcessScheduler.java  # Scheduling algorithms implementation
```

## How to Modify for Your Q2 Data

In `Main.java`, modify the process list with your data from Q2:

```java
// Format: Process(processId, arrivalTime, burstTime)
processes.add(new Process(1, 0, 8));
processes.add(new Process(2, 1, 4));
processes.add(new Process(3, 2, 9));
processes.add(new Process(4, 3, 5));
```

Replace the values with:
- **processId**: Unique identifier for the process
- **arrivalTime**: When the process arrives in the ready queue
- **burstTime**: CPU time required by the process

## How to Run

### Using IntelliJ IDEA:
1. Open the project in IntelliJ IDEA
2. Right-click on `Main.java`
3. Select "Run 'Main.main()'"

### Using Command Line:

**Compile:**
```bash
javac src/main/java/org/example/*.java
```

**Run:**
```bash
java -cp src/main/java org.example.Main
```

### Using Maven:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="org.example.Main"
```

## Understanding the Output

The program displays two tables:

### FCFS (First Come First Serve)
Processes are executed in the order they arrive.

### SJF (Shortest Job First)
Among the processes that have arrived, the one with the shortest burst time is executed first.

### Formulas Used:
- **Completion Time** = Time at which process finishes execution
- **Turnaround Time** = Completion Time - Arrival Time
- **Waiting Time** = Turnaround Time - Burst Time

## Example Output

```
========================================
    CPU SCHEDULING ALGORITHMS
========================================

----------------- FCFS -----------------

Process ID   | Waiting Time    | Turnaround Time
-----------------------------------------------------
1            | 0               | 8              
2            | 7               | 11             
3            | 10              | 19             
4            | 18              | 23             
-----------------------------------------------------
Average Waiting Time: 8.75
Average Turnaround Time: 15.25

----------------- SJF -----------------

Process ID   | Waiting Time    | Turnaround Time
-----------------------------------------------------
1            | 0               | 8              
2            | 7               | 11             
3            | 15              | 24             
4            | 9               | 14             
-----------------------------------------------------
Average Waiting Time: 7.75
Average Turnaround Time: 14.25

========================================
```

## Author

Created for Operating Systems Course - Assignment Q4

## License

This project is open source and available for educational purposes.

