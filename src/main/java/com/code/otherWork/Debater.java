package com.code.otherWork;

import java.util.concurrent.ThreadLocalRandom;

class Debater implements Runnable {
    private static final int REPLIES = 5;
    private static final Object LOCK = new Object();
    public static String lastWord;

    private final String word;

    Debater(String word) {
        this.word = word;
    }

    @Override
    public void run() {
        for (int i = 0; i < REPLIES; i++) {
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(100, 500));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            synchronized (LOCK) {
                System.out.println(word);
                lastWord = word;
            }
        }
    }
}