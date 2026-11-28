package labs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CopyFiles {
    static void main(String[] args) throws IOException {
        Path org = Path.of("resource/copyFiles/org2.txt");
        Path copy = Path.of("src/resource/copyFiles/copied/copy1.txt");
        Path org2 = Path.of("src/resource/copyFiles/org2.txt");
        Path copy2 = Path.of("src/resource/copyFiles/copied/copy2.txt");

        System.out.println("Обычное копирование -> ");
        standardCopy(org, copy, org2, copy2);

        Files.delete(copy);
        Files.delete(copy2);

        System.out.println("Паралельное копирования -> ");
        parallelCopy(org, copy, org2, copy2);

    }

    static void copyFiles(Path originalFile, Path target){
        try {
            Files.copy(originalFile, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void standardCopy(Path original, Path copied, Path original2 , Path copied2){
        double time = System.currentTimeMillis();
        copyFiles(original2, copied2);
        copyFiles(original, copied);
        double timeEnd = System.currentTimeMillis();
        System.out.println("Время обычного копирования: " + (timeEnd - time));
    }

    static void parallelCopy(Path original, Path copied, Path original2 , Path copied2){
        double time = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.submit(() -> {
            copyFiles(original, copied);
            copyFiles(original2, copied2);
        });

        executor.shutdown();
        double timeEnd = System.currentTimeMillis();
        System.out.println("Время паралельного  копирования: " + (timeEnd - time));
    }
}
