package org.example.phase_2;

public class TellerWindow implements Runnable {
    private BankQueue bankQueue;
    private Teller teller;

    public TellerWindow(BankQueue bankQueue) {
        this.bankQueue = bankQueue;
        this.teller = new Teller("", "");
    }

    public void run() {
        try {
            bankQueue.addTeller(this);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public Teller getTeller() {
        return teller;
    }

    public void setTeller(Teller teller) {
        this.teller = teller;
    }

    @Override
    public String toString() {
        return "{ Name: " + teller.getName() + ", number of available tellers: " + bankQueue.getAvailableTellers().size() + " }";
    }
}
