package com.code.labs;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FileFormatDetector {
    private static final Map<String, byte[]> types = Map.of(
            "mp3", new byte[]{0x49, 0x44, 0x33},
            "png", new byte[]{(byte) 0x89, 0x50, 0x4E},
            "gif", new byte[]{0x47, 0x49, 0x46},
            "jpg", new byte[]{(byte) 0xFF, (byte) 0xD8, (byte) 0xFF}
    );


    public static void main(String[] args) {
        String filePath = "src/main/resources/ByHEG.jpg";
        String result = detectFile(filePath);
        System.out.println("Формат файла: " + result);
    }

    public static String detectFile(String file){
        try(FileInputStream in = new FileInputStream(file)) {
            byte[] fileByte = in.readNBytes(3);

            for(Map.Entry<String, byte[]> entry : types.entrySet()){
                if(Arrays.equals(fileByte, entry.getValue())){
                    return entry.getKey();
                }
            }
        }catch (IOException e){
            e.getMessage();
        }
        return "Uncnown";
    }
}
