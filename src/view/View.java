package view;

import controller.Controller;
import exceptions.MyException;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class View {
    private final Map<Integer, Controller> controllers;  // programId -> controller
    private final Scanner scanner;
    private boolean displayFlag = false;;

    public View() {
        this.controllers = new HashMap<>();
        this.scanner = new Scanner(System.in);
        this.displayFlag = false;
    }

    public void addExample(int id, Controller controller) {
        controllers.put(id, controller);
    }

    public void run() {
        while (true) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0":
                    System.out.println("Exiting interpreter...");
                    return;
                case "1":
                case "2":
                case "3":
                    int programId = Integer.parseInt(choice);
                    runProgram(programId);
                    break;
                case "4": //option to toggle the flag
                    setDisplayFlagFromUserInput();
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }

    private void setDisplayFlagFromUserInput() {
        System.out.print("Do you want to display all steps? (yes/no): ");
        String input = scanner.nextLine().trim().toLowerCase();

        if (input.equals("yes") || input.equals("y")) {
            this.displayFlag = true;
            System.out.println("Display set to ON.");
        } else if (input.equals("no") || input.equals("n")) {
            this.displayFlag = false;
            System.out.println("Display set to OFF.");
        } else {
            System.out.println("Invalid input. Flag remains " + (this.displayFlag ? "ON" : "OFF") + ".");
        }
    }

    private void printMenu() {
        System.out.println("\n=== Toy Language Interpreter ===");
        System.out.println("1. Example 1: int v; v=2; Print(v)");
        System.out.println("2. Example 2: int a; int b; a=2+3*5; b=a+1; Print(b)");
        System.out.println("3. Example 3: bool a; int v; a=true; If a Then v=2 Else v=3; Print(v)");
        System.out.println("4. Set step-by-step display (Currently: " + (this.displayFlag ? "ON" : "OFF") + ")");
        System.out.println("0. Exit");
    }

    private void runProgram(int id) {
        Controller controller = controllers.get(id);
        if (controller == null) {
            System.out.println("No program found for ID " + id);
            return;
        }

        controller.setDisplayFlag(this.displayFlag);

        System.out.println("\n=== Running program " + id + " ===\n");
        try {
            controller.allSteps();
        } catch (MyException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
