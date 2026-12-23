package com.code.labs.serverIncrementation;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8000);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Подключено. Введите число: ");
            while (scanner.hasNextLine()) {
                String input = scanner.nextLine().trim();
                out.println(input);

                String response = in.readLine();
                System.out.println("Ответ сервера: " + response);
            }
        } catch (IOException e) {
            System.out.println("Ошибка соединения: " + e.getMessage());
        }
    }
}
