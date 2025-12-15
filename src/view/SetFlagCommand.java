package view;

import controller.Controller;

import java.util.List;
import java.util.Scanner;

public class SetFlagCommand extends Command {

    private List<Controller> controllers;
    private static boolean displayFlag = false; // Static so it's shared

    public SetFlagCommand(String key, String desc, List<Controller> controllers) {
        super(key, desc);
        this.controllers = controllers;
    }

    @Override
    public void execute() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Do you want to display all steps? (yes/no): ");
        String input = scanner.nextLine().trim().toLowerCase();

        if (input.equals("yes") || input.equals("y")) {
            displayFlag = true;
            System.out.println("Display set to ON.");
        } else if (input.equals("no") || input.equals("n")) {
            displayFlag = false;
            System.out.println("Display set to OFF.");
        } else {
            System.out.println("Invalid input. Flag remains unchanged.");
            return; // Don't update
        }

        // Update all controllers
        for (Controller c : controllers) {
            c.setDisplayFlag(displayFlag);
        }
    }

    // Override to dynamically show ON/OFF in the menu
    @Override
    public String getDescription() {
        String status = displayFlag ? "ON" : "OFF";
        return super.getDescription() + " (Currently: " + status + ")";
    }
}
