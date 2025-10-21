package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProcessScheduler {

    /**
     * Implements First Come First Serve (FCFS) scheduling algorithm
     */
    public static void fcfsScheduling(List<Process> processes) {
        // Sort processes by arrival time
        processes.sort(Comparator.comparingInt(Process::getArrivalTime)
                .thenComparingInt(Process::getProcessId));

        int currentTime = 0;

        for (Process process : processes) {
            // If CPU is idle, move time to next process arrival
            if (currentTime < process.getArrivalTime()) {
                currentTime = process.getArrivalTime();
            }

            // Calculate waiting time
            int waitingTime = currentTime - process.getArrivalTime();
            process.setWaitingTime(waitingTime);

            // Calculate completion time
            currentTime += process.getBurstTime();
            process.setCompletionTime(currentTime);

            // Calculate turnaround time
            int turnaroundTime = process.getCompletionTime() - process.getArrivalTime();
            process.setTurnaroundTime(turnaroundTime);
        }
    }

    /**
     * Implements Shortest Job First (SJF) scheduling algorithm (non-preemptive)
     */
    public static void sjfScheduling(List<Process> processes) {
        int currentTime = 0;
        int completed = 0;
        int n = processes.size();
        boolean[] isCompleted = new boolean[n];

        while (completed < n) {
            int minBurstTime = Integer.MAX_VALUE;
            int selectedProcess = -1;

            // Find the process with minimum burst time that has arrived
            for (int i = 0; i < n; i++) {
                if (!isCompleted[i] && 
                    processes.get(i).getArrivalTime() <= currentTime &&
                    processes.get(i).getBurstTime() < minBurstTime) {
                    minBurstTime = processes.get(i).getBurstTime();
                    selectedProcess = i;
                }
            }

            // If no process is ready, move time forward
            if (selectedProcess == -1) {
                currentTime++;
                continue;
            }

            Process process = processes.get(selectedProcess);

            // Calculate waiting time
            int waitingTime = currentTime - process.getArrivalTime();
            process.setWaitingTime(waitingTime);

            // Execute the process
            currentTime += process.getBurstTime();
            process.setCompletionTime(currentTime);

            // Calculate turnaround time
            int turnaroundTime = process.getCompletionTime() - process.getArrivalTime();
            process.setTurnaroundTime(turnaroundTime);

            isCompleted[selectedProcess] = true;
            completed++;
        }
    }

    /**
     * Displays scheduling results in a formatted table
     */
    public static void displayResults(List<Process> processes, String algorithmName) {
        System.out.println("\n----------------- " + algorithmName + " -----------------\n");
        System.out.printf("%-12s | %-15s | %-15s%n", "Process ID", "Waiting Time", "Turnaround Time");
        System.out.println("-----------------------------------------------------");

        double totalWaitingTime = 0;
        double totalTurnaroundTime = 0;

        // Sort by process ID for display
        List<Process> sortedProcesses = new ArrayList<>(processes);
        sortedProcesses.sort(Comparator.comparingInt(Process::getProcessId));

        for (Process process : sortedProcesses) {
            System.out.printf("%-12d | %-15d | %-15d%n",
                    process.getProcessId(),
                    process.getWaitingTime(),
                    process.getTurnaroundTime());

            totalWaitingTime += process.getWaitingTime();
            totalTurnaroundTime += process.getTurnaroundTime();
        }

        System.out.println("-----------------------------------------------------");
        System.out.printf("Average Waiting Time: %.2f%n", totalWaitingTime / processes.size());
        System.out.printf("Average Turnaround Time: %.2f%n", totalTurnaroundTime / processes.size());
    }

    /**
     * Creates a deep copy of the process list
     */
    public static List<Process> copyProcessList(List<Process> original) {
        List<Process> copy = new ArrayList<>();
        for (Process p : original) {
            copy.add(new Process(p.getProcessId(), p.getArrivalTime(), p.getBurstTime()));
        }
        return copy;
    }
}

