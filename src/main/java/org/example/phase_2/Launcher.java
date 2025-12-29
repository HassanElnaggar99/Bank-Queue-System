package org.example.phase_2;

import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        try {
            Application.launch(BankGUI_Application.class, args);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
