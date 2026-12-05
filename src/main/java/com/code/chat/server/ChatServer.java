package com.code.chat.server;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

class ChatServer implements Runnable{
    static final int PORT = 5000;
    static final String [] COLORS = { "\u001B[31m", "\u001B[32m", "\u001B[33m", "\u001B[34m", "\u001B[35m", "\u001B[36m" };
    static final String END_COLOR = "\u001B[0m";
    static final String GREY = "\u001B[90m";
    final AtomicInteger counter = new AtomicInteger();
    final Map<String , ChatServer> clients = new ConcurrentHashMap<>();

    final Socket socket;
    String name, color;
    PrintWriter out;
    volatile String target;

    ChatServer(Socket socket) {
        this.socket = socket;
    }

    public static void main(String[] args) {
        try(ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Сервер запущен-------");
            while (true){
                Socket s = serverSocket.accept();
                new Thread(new ChatServer(s)).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {

    }
}
