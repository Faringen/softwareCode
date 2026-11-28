package com.code.labs;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

public class NIOCopy {
    static void copySync(Path source, Path target){
        try(FileChannel channelIn = FileChannel.open(source, StandardOpenOption.READ)){
            FileChannel channelOut = FileChannel.open(target, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
            long pos = 0;
            long size = channelIn.size();
            while (pos < size){
                pos += channelIn.transferTo(pos, size - pos, channelOut);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Path pathOfSource = Path.of("src/main/resources/copied/copy.txt");
         copySync(pathOfSource, Path.of("src/main/resources/copied/copySync.txt"));

    }
}
