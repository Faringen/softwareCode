package com.code.chat.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) {
        String host = System.getenv().getOrDefault("SERVER_HOST", "chat-server");
        int port = 8080;

        try (
                Socket socket = new Socket(host, port);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.print("Введите ваше имя: ");
            String name = scanner.nextLine();
            System.out.println("Вы вошли в чат. Пишите сообщения:");

            // Поток для чтения сообщений от собеседника
            Thread readerThread = new Thread(() -> {
                try {
                    String serverMessage;
                    while ((serverMessage = in.readLine()) != null) {
                        System.out.println("\r" + serverMessage);
                        System.out.print("> ");
                    }
                } catch (IOException e) {
                    System.out.println("\nСоединение с сервером разорвано.");
                }
            });
            readerThread.setDaemon(true);
            readerThread.start();

            // Основной цикл отправки сообщений
            while (true) {
                System.out.print("> ");
                String text = scanner.nextLine();
                if ("exit".equalsIgnoreCase(text)) break;
                out.println("[" + name + "]: " + text);
            }
        } catch (IOException e) {
            System.err.println("Ошибка подключения к серверу: " + e.getMessage());
        }
    }
}