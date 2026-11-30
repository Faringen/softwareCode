package com.code.labs;

import javazoom.jl.player.Player;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URLConnection;
import java.nio.file.FileStore;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class DownloaderAndPlayer {

    static String fileLink = "src/main/resources/link";


    public static void main(String[] args) {
        try {
            List<String> listURL = Files.readAllLines(Path.of(fileLink));
            String[] pictureURL = listURL.get(0).split("\\s+", 2);
            String[] musicURL = listURL.get(1).split("\\s+", 2);
            ExecutorService service = Executors.newFixedThreadPool(2);
            service.submit(() -> downloadFile(pictureURL[0], pictureURL[1]));
            service.submit(() ->{
                downloadFile(musicURL[0], musicURL[1]);
                play(musicURL[1]);
            });

            service.shutdown();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void play(String playerTarget) {
        System.out.println("Воспроизведение музыки...");
        try(InputStream in = new BufferedInputStream(new FileInputStream(playerTarget))) {
            new Player(in).play();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void downloadFile(String url, String target){
        try {
            URLConnection connection = URI.create(url).toURL().openConnection();
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            Path pathTarget = Path.of(target);
        if (pathTarget.getParent() != null) Files.createDirectories(pathTarget.getParent());
        InputStream in = connection.getInputStream();
        Files.copy(in, pathTarget, StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Файл скачен по пути: "+ pathTarget);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
