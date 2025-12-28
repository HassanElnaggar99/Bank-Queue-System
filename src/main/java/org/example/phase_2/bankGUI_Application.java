package org.example.phase_2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class bankGUI_Application extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        BankQueue bank = new BankQueue();
        ExecutorService executor = Executors.newFixedThreadPool(4);



        FXMLLoader fxmlLoader = new FXMLLoader(bankGUI_Application.class.getResource("bankGUI-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        scene.getStylesheets().add(getClass().getResource("bankGUI.css").toExternalForm());

        bankGUI_Controller guiController = (bankGUI_Controller) fxmlLoader.getController();
        guiController.setData(bank, executor);


        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(event -> {
            executor.shutdownNow();
            try {
                executor.awaitTermination(1, TimeUnit.MINUTES);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("Remaining reservations: " + bank.getReservations());
            System.out.println("Remaining tellers: " + bank.getAvailableTellers());
        });
    }
}
