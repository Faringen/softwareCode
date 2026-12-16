package com.code.labs.RabbitAndTurtul;

public class AnimalThread extends Thread {
    private static final int DISTANCE = 100;

    private final String animalName;
    private volatile int animalPriority;
    private volatile int meters = 0;

    public AnimalThread(String animalName, int animalPriority) {
        super(animalName);
        this.animalName = animalName;
        changePriority(animalPriority);
    }

    public void changePriority(int newPriority) {
        animalPriority = newPriority;
        setPriority(newPriority);
    }

    public int getMeters() {
        return meters;
    }

    public boolean isFinished() {
        return meters >= DISTANCE;
    }

    @Override
    public void run() {
        while (!isFinished()) {
            meters++;
            if (meters % 10 == 0) {
                System.out.println(animalName + ": " + meters + " м (приоритет " + animalPriority + ")");
            }
            try {
                // чем выше приоритет, тем короче пауза
                Thread.sleep((11 - animalPriority) * 10L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(animalName + " на финише!");
    }
}