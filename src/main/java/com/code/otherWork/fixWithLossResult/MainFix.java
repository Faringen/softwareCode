package com.code.otherWork.fixWithLossResult;

import java.util.Scanner;

public class MainFix {
    public static void main(String[] args) throws InterruptedException {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите X (1 – AtomicInteger; 2 – synchronized): ");
        int x = in.nextInt();
        if (x != 1 && x != 2) {
            System.out.println("Ошибка: введите 1 или 2.");
            return;
        }

        new InterferenceExample(x).example();
    }
}
