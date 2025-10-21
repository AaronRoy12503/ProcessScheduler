package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create list of processes
        // Format: Process(processId, arrivalTime, burstTime)
        List<Process> processes = new ArrayList<>();
        
        // Sample processes - You can modify these values as per your Q2 data
        processes.add(new Process(1, 0, 8));
        processes.add(new Process(2, 1, 4));
        processes.add(new Process(3, 2, 9));
        processes.add(new Process(4, 3, 5));

        System.out.println("========================================");
        System.out.println("    CPU SCHEDULING ALGORITHMS");
        System.out.println("========================================");

        // FCFS Scheduling
        List<Process> fcfsProcesses = ProcessScheduler.copyProcessList(processes);
        ProcessScheduler.fcfsScheduling(fcfsProcesses);
        ProcessScheduler.displayResults(fcfsProcesses, "FCFS");

        // SJF Scheduling
        List<Process> sjfProcesses = ProcessScheduler.copyProcessList(processes);
        ProcessScheduler.sjfScheduling(sjfProcesses);
        ProcessScheduler.displayResults(sjfProcesses, "SJF");

        System.out.println("\n========================================");
    }
}