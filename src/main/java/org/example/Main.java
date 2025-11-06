package org.example;

/**
 * @author Sidorin Aleksei
 * @version 1.0
 * @since 06.11.2025
 */
public class Main {
    private static final Object lock = new Object();
    private static boolean evenTurn = false;

    public static void main(String[] args) {
        final int maxNumber = 10;

        Thread oddThread = new Thread(() -> {
            for (int i = 1; i <= maxNumber; i += 2) {
                synchronized (lock) {
                    while (evenTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println(Thread.currentThread().getName() + ": Нечетный: " + i);
                    evenTurn = true;
                    lock.notify();
                }
            }
        });

        Thread evenThread = new Thread(() -> {
            for (int i = 2; i <= maxNumber; i += 2) {
                synchronized (lock) {
                    while (!evenTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println(Thread.currentThread().getName() + ": Четный: " + i);
                    evenTurn = false;
                    lock.notify();
                }
            }
        });

        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("End");
    }
}