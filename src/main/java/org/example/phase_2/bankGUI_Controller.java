package org.example.phase_2;

import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class bankGUI_Controller implements Mediator {
    @FXML
    private Button getTicketBtn;
    @FXML
    private Button addTellerBtn;
    @FXML
    private Pane queueBox;
    @FXML
    private Button randomBtn;
    @FXML
    private VBox currentServe;

    private BankQueue bank;
    private ExecutorService executor;

    public void setData(BankQueue bank, ExecutorService executor) {
        this.bank = bank;
        this.executor = executor;
    }

    @Override
    @FXML
    public void getTicket() {
//        executor.execute(new Reservation(bank));
//        handleChange();

        Task<Void> task = new Task<>() {
            @Override
            protected Void call() {
                new Reservation(bank).run();
                return null;
            }
        };

        task.setOnSucceeded(e -> handleChange());

        executor.execute(task);

    }

    @Override
    @FXML
    public void addTeller() {
//        executor.execute(new TellerWindow(bank));
//        handleChange();

        Task<Void> task = new Task<>() {
            @Override
            protected Void call() {
                new TellerWindow(bank).run();
                return null;
            }
        };

        task.setOnSucceeded(e -> handleChange());

        executor.execute(task);

    }

    public void handleChange() {
        queueBox.getChildren().clear();
        Label header = new Label("Current Queue");
        header.getStyleClass().add("client");
//        header.setPrefWidth(300);
        queueBox.getChildren().add(header);
        ArrayList<Reservation> reservations = bank.getReservations();
        for (int i = 0; i < reservations.size() && i < 10; i++) {
            Reservation r = reservations.get(i);
            Label label = new Label(String.valueOf(r.getNumber()));
//            label.setPrefWidth(300);
            label.getStyleClass().add("client");
            queueBox.getChildren().add(label);
        }

        if (bank.getLastServed() != null) {
            currentServe.getChildren().clear();
            Label label1 = new Label("Now Serving:");
            label1.getStyleClass().add("serve");
            Label label2 = new Label(String.valueOf(bank.getLastServed().getReservation().getNumber()));
            label2.getStyleClass().add("serve");
            label2.getStyleClass().add("bigText");
            currentServe.getChildren().addAll(label1, label2);
        }
    }


    @Override
    @FXML
    public void runRandom() {
        Random rnd= new Random();
        int count = 10;
        for (int i = 0; i < count; i++) {
            int rndInt = rnd.nextInt(3);
            if (rndInt == 0) {
                addTeller();
            } else {
                getTicket();
            }
        }
    }

}
