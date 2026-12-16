package com.code.chat.client;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {
    static final String HOST = "100.95.155.34";
    static final int PORT = 5000;

    public static void main(String[] args) throws IOException {
        System.setOut(new PrintStream(System.out, true));
        Scanner sc = new Scanner(System.in);

        Socket s = new Socket();
        try {
            s.connect(new InetSocketAddress(HOST, PORT), 5000);
        } catch (IOException e) {
            System.out.println("Не удалось подключиться к " + HOST + ":" + PORT + " — " + e.getMessage());
            return;
        }

        BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(
                new OutputStreamWriter(s.getOutputStream()), true);

        Thread reader = new Thread(() -> {
            try {
                String l;
                while ((l = in.readLine()) != null) System.out.println(l);
            } catch (IOException ignored) {}
            System.out.println("Соединение закрыто");
            System.exit(0);
        });
        reader.setDaemon(true);
        reader.start();

        while (sc.hasNextLine()) out.println(sc.nextLine());
        s.close();
    }
}