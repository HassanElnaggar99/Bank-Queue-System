package org.example.phase_2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BankGUI_Application extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        File file = new File("Logs.txt");
        PrintWriter logsWriter = new PrintWriter(file);

        BankQueue bank = new BankQueue();
        bank.setLogsWriter(logsWriter);
        ExecutorService executor = Executors.newFixedThreadPool(4);

        FXMLLoader fxmlLoader = new FXMLLoader(BankGUI_Application.class.getResource("BankGUI-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(getClass().getResource("BankGUI.css").toExternalForm());

        BankGUI_Controller guiController = (BankGUI_Controller) fxmlLoader.getController();
        guiController.setData(bank, executor);


        stage.setTitle("Bank!");
        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(event -> {
            executor.shutdownNow();
            try {
                executor.awaitTermination(1, TimeUnit.MINUTES);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                logsWriter.println(e.getMessage());
            }

            System.out.println("Remaining reservations: " + bank.getReservations().size() + " " + bank.getReservations());
            System.out.println("Remaining tellers: " + bank.getAvailableTellers().size() + " " + bank.getAvailableTellers());

            logsWriter.println("Remaining reservations: " + bank.getReservations().size() + " " + bank.getReservations());
            logsWriter.println("Remaining tellers: " + bank.getAvailableTellers().size() + " " + bank.getAvailableTellers());
            logsWriter.close();
        });
    }
}
