package com.code.labs.RabbitAndTurtul;

public class RabbitAndTurtle {
    private static final int GAP = 10; // отставание, при котором меняем приоритеты

    public static void main(String[] args) throws InterruptedException {
        AnimalThread rabbit = new AnimalThread("Кролик", Thread.MAX_PRIORITY);
        AnimalThread turtle = new AnimalThread("Черепаха", Thread.MIN_PRIORITY);

        rabbit.start();
        turtle.start();

        while (!rabbit.isFinished() && !turtle.isFinished()) {
            int diff = rabbit.getMeters() - turtle.getMeters();

            if (diff >= GAP) {
                boost(turtle, rabbit);
            } else if (diff <= -GAP) {
                boost(rabbit, turtle);
            }
            Thread.sleep(5);
        }

        AnimalThread winner = rabbit.isFinished() ? rabbit : turtle;
        rabbit.join();
        turtle.join();
        System.out.println("Победитель: " + winner.getName());
    }

    private static void boost(AnimalThread lagging, AnimalThread leader) {
        if (lagging.getPriority() == Thread.MAX_PRIORITY) {
            return;
        }
        lagging.changePriority(Thread.MAX_PRIORITY);
        leader.changePriority(Thread.MIN_PRIORITY);
        System.out.println(">>> " + lagging.getName() + " отстаёт (" + lagging.getMeters()
                + " м против " + leader.getMeters() + " м), повышаем приоритет");
    }
}