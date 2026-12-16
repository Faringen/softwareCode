package com.code.otherWork;


import static com.code.otherWork.Debater.lastWord;

public class EggOrChicken {


    public static void main(String[] args) throws InterruptedException {
        Thread chicken = new Thread(new Debater("Курица"));
        Thread egg = new Thread(new Debater("Яйцо"));

        System.out.println("Спор начался!");
        chicken.start();
        egg.start();

        chicken.join();
        egg.join();

        System.out.println("Последнее слово: " + lastWord);
        System.out.println("Победитель спора: первым появилось(-ась) " + lastWord);
    }
}