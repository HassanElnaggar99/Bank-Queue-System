package org.example.phase_2;

public class Reservation implements Runnable {
    private BankClient client;
    private int number;
    private int remaining;
    private BankQueue bankQueue;

    public Reservation(BankQueue bankQueue) {
        this.bankQueue = bankQueue;
        this.client = new BankClient("", "");
    }

    public Reservation(BankQueue bankQueue, String name, String id) {
        this.bankQueue = bankQueue;
        this.client = new BankClient(name, id);
        this.number = -1;
        this.remaining = -1;
    }

    public BankClient getClient() {
        return client;
    }

    public void setClient(BankClient client) {
        this.client = client;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getRemaining() {
        return remaining;
    }

    public void setRemaining(int remaining) {
        this.remaining = remaining;
    }

    @Override
    public String toString() {
        return "{ Number: " + number + ", Name: " + client.getName() + ", remaining: " + remaining
                + " clients before you }";
    }

    public void run() {
        try {
            bankQueue.addReservation(this);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
