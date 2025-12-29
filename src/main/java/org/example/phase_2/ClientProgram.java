// Old CLI Client

/*
package org.example.phase_2;

*/
/*
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ClientProgram {
    public static void main(String[] args) throws InterruptedException {
        BankQueue NBE = new BankQueue();

        Reservation a1 = new Reservation(NBE, "Hassan", "1");
        Reservation a2 = new Reservation(NBE, "Ali", "2");
        Reservation a3 = new Reservation(NBE, "Omar", "3");
        Reservation a4 = new Reservation(NBE, "Mohamed", "4");

        TellerWindow t1 = new TellerWindow(NBE);
        TellerWindow t2 = new TellerWindow(NBE);


        ExecutorService executor=Executors.newCachedThreadPool();
        executor.execute(a1);
        executor.execute(a2);
        executor.execute(a3);
        executor.execute(t1);
        executor.execute(t2);
        executor.execute(a4);
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Remaining reservations: " + NBE.getReservations());

    }
}
*//*



import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ClientProgram {
    public static void main(String[] args) throws InterruptedException {
        BankQueue bank = new BankQueue();
//        ExecutorService executor = Executors.newCachedThreadPool();
        ExecutorService executor = Executors.newFixedThreadPool(5);
        int count = 5;
        for (int i = 0; i < count; i++) {
            executor.execute(new Reservation(bank));
            executor.execute(new TellerWindow(bank));
        }

*/
/*
        for (int i = 0; i < count; i++) {
            executor.execute(new Reservation(bank));
            executor.execute(new Reservation(bank));
            executor.execute(new TellerWindow(bank));
        }
*//*


*/
/*
        for (int i = 0; i < count; i++) {
            executor.execute(new Reservation(bank));
            executor.execute(new TellerWindow(bank));
            executor.execute(new TellerWindow(bank));
        }
*//*


        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Remaining reservations: " + bank.getReservations());
        System.out.println("Remaining tellers: " + bank.getAvailableTellers());

    }
}
*/
