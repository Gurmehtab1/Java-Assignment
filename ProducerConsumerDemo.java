package com.assignmenttwo.demo;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerDemo {
    private static final int CAPACITY = 3;

    static class SharedBuffer {
        private final Queue<Integer> queue = new LinkedList<>();

        public synchronized void produce(int value) throws InterruptedException {
            while (queue.size() == CAPACITY) {
                wait();
            }
            queue.add(value);
            System.out.println("Produced: " + value);
            notifyAll();
        }

        public synchronized int consume() throws InterruptedException {
            while (queue.isEmpty()) {
                wait();
            }
            int value = queue.remove();
            System.out.println("Consumed: " + value);
            notifyAll();
            return value;
        }
    }

    public static void run() {
        SharedBuffer buffer = new SharedBuffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer");

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        }
    }
}
