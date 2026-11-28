package com.code.labs;

import java.util.HashMap;
import java.util.Map;

public class FileFormatDetector {
    private static Map<String, byte[]> types;
    static {
        types = new HashMap<>();
        types.put("mp3", new byte[] {0x49, 0x44, 0x33});
        types.put("png", new byte[] {});
    }
}
