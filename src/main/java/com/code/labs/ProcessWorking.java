package com.code.labs;

import java.io.IOException;
import java.util.Scanner;

public class ProcessWorking {
    static final String  processName = "notepad";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Тест комментарий
        try {
            Process process = new ProcessBuilder(processName).start();

            System.out.println("Процесс '" + processName + "' успешно запущен.");

            System.out.println();
            System.out.println(process.info());

            while (true) {
                System.out.print("\nЗавершить y/n? ");
                String answer = scanner.nextLine().trim().toLowerCase();

                if(answer.equals("y")){
                    process.destroy();
                    System.out.println("Процесс завершён");
                    break;
                }
                else if (answer.equals("n")) {
                    System.out.println("Процесс оставлен запущенным.");
                    break;
                }else {
                    System.out.println("Неоректный ввод.");
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
