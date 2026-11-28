package labs;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Downloader {
     static Scanner in = new Scanner(System.in);


    public static void  downloadFile(String fileURL, String directory) throws IOException {
        URL url = URI.create(fileURL).toURL();
        String fileName = Paths.get(fileURL).getFileName().toString();

        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestProperty("Counter-Type", "Mozilla/5.0");

        int statusCode = connection.getResponseCode();
        if(statusCode != 200) throw new IOException("Сервер вернул код "+ statusCode);

        String pathForFile;
        if (directory.isEmpty()) pathForFile = fileName;
        else pathForFile = directory + "/" + fileName;
        System.out.println("Загрузка файла по директории " + directory + ".....");
        try(InputStream stream = connection.getInputStream()) {
            Files.copy(stream, Path.of(pathForFile), StandardCopyOption.REPLACE_EXISTING);
        }
        System.out.println("Файл " + fileName + " загружен успешно");

        connection.disconnect();

    }

    static void main(String[] args) throws IOException {

        String pictureURL = "https://i.yapx.ru/ByHEG.jpg";
        String musicURL = "https://populars-music.ru/uploads/files/parser/betkhoven-lunnaja-sonata.mp3";

        System.out.println("Введите куда нужно загрузить музыку и картинку(без последнего слеша): ");
        String directory = in.nextLine();

        System.out.println("Загрузка файлов.....");
        downloadFile(pictureURL, directory);
        downloadFile(musicURL, directory);
    }
}

