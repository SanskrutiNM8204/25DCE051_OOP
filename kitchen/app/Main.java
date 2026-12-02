package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        DaySales daySales = new DaySales();

        Counter[] counters = {
            new DineInCounter(
                new String[] {"Pasta", "Shushi", "Soup", "Pizza"},
                daySales
            ),
            new OnlineCounter(
                new String[] {"Soup", "Pasta", "Burger", "Pizza"},
                daySales
            )
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("----------- Day summary ----------");

        for (Counter counter : counters) {
            System.out.printf("%s: %d bill(s), %d rejected, Rs. %d%n",
                counter.getName(),
                counter.getBills(),
                counter.getRejected(),
                counter.getAmount()
            );
        }

        int totalRejected = 0;
        for (Counter counter : counters) {
            totalRejected = totalRejected + counter.getRejected();
        }

        System.out.println("Total bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + totalRejected);
        System.out.println("Day total: Rs. " + daySales.getTotal());
        System.out.println("----------------------------------");
    }
}
