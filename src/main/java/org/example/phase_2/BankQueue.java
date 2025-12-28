package org.example.phase_2;

import java.util.ArrayList;

public class BankQueue {
    private volatile ArrayList<Reservation> clientsQueue = new ArrayList<>();
    private volatile ArrayList<TellerWindow> tellersQueue = new ArrayList<>();
    private volatile int totalNumber;

    public BankQueue() {
//        this.clientsQueue = new ArrayList<>();
//        this.tellersQueue = new ArrayList<>();
        this.totalNumber = 0;
    }

    public synchronized void addReservation(Reservation reservation) throws InterruptedException {
        totalNumber++;
        reservation.setNumber(totalNumber);
        reservation.setRemaining(getRemaining());
        System.out.println("Number: " + reservation.getNumber() + ", " + reservation.getClient() + " added to queue");
        clientsQueue.add(reservation);
        serveClient();
    }

    private synchronized int getRemaining() {
        if (clientsQueue.isEmpty()) {
            return 0;
        }
        return totalNumber - getNextNumber();
    }

    private synchronized int getNextNumber() {
        if (clientsQueue.isEmpty()) {
            return 0;
        }
        return clientsQueue.getFirst().getNumber();
    }

    /*
    public synchronized boolean deleteReservation(Reservation reservation) {
        if (peopleQueue == null || peopleQueue.isEmpty()) {
            return false;
        }
        return peopleQueue.remove(reservation);
    }
    */

    public synchronized void addTeller(TellerWindow tellerWindow) throws InterruptedException {
        tellersQueue.add(tellerWindow);
        serveClient();
    }

    public synchronized void serveClient() throws InterruptedException {
        if (clientsQueue.isEmpty() || tellersQueue.isEmpty()) {
            return;
        }

        Reservation reservation = clientsQueue.get(0);
        TellerWindow tellerWindow = tellersQueue.get(0);
        System.out.println("Number: " + reservation.getNumber() + ", " + reservation.getClient()
                + " is served by " + tellerWindow.getTeller());
        clientsQueue.remove(0);
        tellersQueue.remove(0);
    }

/*
    public synchronized Reservation removeReservation() throws InterruptedException {
        while (clientsQueue.isEmpty()) {
            Thread.sleep(1000);
//            Thread.yield();
//            return null;
        }

        Reservation reservation = clientsQueue.get(0);
        System.out.println("Number: " + reservation.getNumber() + ", " + reservation.getClient() + " removed from queue");

        return clientsQueue.remove(0);

    }
*/

    public ArrayList<Reservation> getReservations() {
        return clientsQueue;
    }

    public ArrayList<TellerWindow> getAvailableTellers() {
        return tellersQueue;
    }
}
