/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package todolistapp;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author STSambo
 */


    /**
     * @param args the command line arguments
     */

// Enum for task priority
enum TaskPriority {
    LOW,
    MEDIUM,
    HIGH
}

public class TodoListApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Arrays to store tasks and priorities
        String[] tasks = new String[10];
        TaskPriority[] priorities = new TaskPriority[10];

        // =========================
        // ADD TASKS WITH VALIDATION
        // =========================
        for (int i = 0; i < tasks.length; i++) {

            boolean valid = false;

            // Nested loop validation
            while (!valid) {

                System.out.print("Enter a task: ");
                String task = input.nextLine().trim().toLowerCase();

                // Validate task length
                if (task.length() < 3) {
                    System.out.println("Task must be at least 3 characters long.");
                    continue;
                }

                // Choose priority
                System.out.println("Choose Priority:");
                System.out.println("1. LOW");
                System.out.println("2. MEDIUM");
                System.out.println("3. HIGH");

                int choice = input.nextInt();
                input.nextLine();

                TaskPriority priority = null;

                switch (choice) {
                    case 1 -> priority = TaskPriority.LOW;
                    case 2 -> priority = TaskPriority.MEDIUM;
                    case 3 -> priority = TaskPriority.HIGH;
                    default -> System.out.println("Invalid priority choice.");
                }

                // Validate priority
                if (priority == null) {
                    System.out.println("Priority cannot be null.");
                    continue;
                }

                // Store task and priority
                tasks[i] = task;
                priorities[i] = priority;

                valid = true;
            }

            // Ask if user wants to continue adding tasks
            System.out.print("Add another task? (yes/no): ");
            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("no")) {
                break;
            }
        }

        // =========================
        // DISPLAY TASKS USING FOR LOOP
        // =========================
        System.out.println("\nTASKS USING FOR LOOP");

        for (int i = 0; i < tasks.length; i++) {
            if (tasks[i] != null) {
                System.out.println((i + 1) + ". " + tasks[i]
                        + " | Priority: " + priorities[i]);
            }
        }

        // =========================
        // DISPLAY TASKS USING FOR-EACH LOOP
        // =========================
        System.out.println("\nTASKS USING ENHANCED FOR LOOP");

        int count = 0;

        for (String task : tasks) {
            if (task != null) {
                System.out.println((count + 1) + ". " + task
                        + " | Priority: " + priorities[count]);
            }
            count++;
        }

        // =========================
        // SEARCH TASK
        // =========================
        System.out.print("\nEnter a word to search for: ");
        String searchWord = input.nextLine().toLowerCase();

        // String to char[] conversion
        char[] chars = searchWord.toCharArray();

        System.out.println("Characters entered:");

        for (char c : chars) {
            System.out.print(c + " ");
        }

        System.out.println("\nMatching Tasks:");

        for (int i = 0; i < tasks.length; i++) {
            if (tasks[i] != null && tasks[i].contains(searchWord)) {
                System.out.println((i + 1) + ". " + tasks[i]
                        + " | Priority: " + priorities[i]);
            }
        }

        // =========================
        // UPDATE TASK USING WHILE LOOP
        // =========================
        int updateNumber = -1;

        while (updateNumber < 1 || updateNumber > tasks.length
                || tasks[updateNumber - 1] == null) {

            System.out.print("\nEnter task number to update: ");
            updateNumber = input.nextInt();
            input.nextLine();

            if (updateNumber < 1 || updateNumber > tasks.length
                    || tasks[updateNumber - 1] == null) {

                System.out.println("Invalid task number. Try again.");
            }
        }

        System.out.print("Enter new task description: ");
        String newTask = input.nextLine().toUpperCase();

        tasks[updateNumber - 1] = newTask;

        System.out.println("Task updated successfully.");

        // =========================
        // DELETE TASK USING DO-WHILE LOOP
        // =========================
        int deleteNumber;

        System.out.print("\nEnter task number to delete: ");
        deleteNumber = input.nextInt();
        input.nextLine();

        String confirm;

        do {
            System.out.print("Are you sure you want to delete this task? (yes/no): ");
            confirm = input.nextLine().toLowerCase();

        } while (!confirm.equals("yes") && !confirm.equals("no"));

        if (confirm.equals("yes")) {
            if (deleteNumber >= 1 && deleteNumber <= tasks.length && tasks[deleteNumber - 1] != null) {
    tasks[deleteNumber - 1] = null;
    priorities[deleteNumber - 1] = null;
    System.out.println("Task deleted.");
} else {
    System.out.println("Invalid task number.");
}

            priorities[deleteNumber - 1] = null;

            System.out.println("Task deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }

        // =========================
        // ARRAYLIST OF COMPLETED TASKS
        // =========================
        ArrayList<String> completedTasks = new ArrayList<>();

        completedTasks.add("Finish Java assignment");
        completedTasks.add("Submit project report");

        System.out.println("\nCOMPLETED TASKS");

        for (String completed : completedTasks) {
            System.out.println(completed);
        }

        input.close();
    }
}
    
