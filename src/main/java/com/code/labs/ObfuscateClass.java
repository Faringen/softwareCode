package com.code.labs;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ObfuscateClass {
    static final List<String> MAIN_WORDS = Arrays.asList(
            "class", "static", "void", "boolean", "double", "String",
            "final", "while", "true", "false", "System", "else", "if", "try",
            "catch", "out", "println", "new", "public", "private", "import", "package",
            "break", "catch", "throw","in", "equals", "IOException", "Process", "ProcessBuilder",
            "start", "info", "destroy", "RuntimeException"
    );

    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(System.in);

        String pathIn = in.nextLine();
        File file = new File(pathIn);
        if(!file.isDirectory()) {
            System.out.println("Путь указан неверно");
            return;
        }

        String pathOut = in.nextLine();
        File dirOut = new File(pathOut);

        obfuscate(file, dirOut);
    }

    private static void obfuscate(File file, File dirOut) throws IOException {
        String source = Files.readString(file.toPath());

        String withoutComment = deleteComment(source);

        StringBuilder header = new StringBuilder();
        StringBuilder body = new StringBuilder();
        for(String line : withoutComment.split("\n", -1)){
            String t = line.trim();
            if(t.startsWith("package ") || t.startsWith("import ")){
                header.append(t).append("\n");
            }else{
                body.append(line).append("\n");
            }
        }
        String b = body.toString();

        String className = findClassName(b);
        if(className == null) return;

        Map<String, String> renameMap = generateName(collectIdentifiers(body.toString(), className));
        String result = header + renameMin(body.toString(), renameMap);

        File out = new File(dirOut, renameMap.get(className) + ".java");
        Files.write(out.toPath(), result.getBytes(StandardCharsets.UTF_8));
    }

    private static String  renameMin(String code, Map<String, String> renameMap) {
        StringBuilder result = new StringBuilder();
        boolean inStr = false, inChar = false, last = false;
        int n = code.length();
        for (int i = 0; i < n; i++) {
            char c = code.charAt(i);
            if(inStr||inChar){
                result.append(c);
                if(c == '\\' && i + 1 < n) result.append(code.charAt(++i));
                else if (inStr && c == '"') inStr = false;
                else if (inChar && c == '\'') inChar = false;
                last = false;
                continue;
            }
            if(c == '"' || c == '\''){
                if(c == '"') inStr = true;
                else inChar = true;
                result.append(c);
                last = false;
            }else if (Character.isJavaIdentifierStart(c)){
                int start = i;
                while (i + 1 < n && Character.isJavaIdentifierPart(code.charAt(i + 1))) i++;
                String id = code.substring(start, i+1);
                result.append(renameMap.getOrDefault(id, id));
                last = false;
            }else if (c == '\n' || c == '\r' || c == '\t' || c == ' '){
                if (!last){
                    result.append(' ');
                    last = true;
                }
            }
            else {
                result.append(c);
                last = false;
            }

        }
        return result.toString().trim();
    }

    private static Map<String, String> generateName(Set<String> strings) {
        Map<String, String> result = new HashMap<>();
        int i = 1;
        for (String id : strings){
            String name;
            do {
                int n = i++;
                StringBuilder sb = new StringBuilder();
                while (n>0){
                    sb.insert(0, (char) ('a' + (n-1)%26));
                    n = (n-1)/26;
                }
                name = sb.toString();
            } while (MAIN_WORDS.contains(name));
            result.put(id, name);
        }
        return result;
    }

    private static Set<String> collectIdentifiers(String string, String className) {
        StringBuilder blank = new StringBuilder(string);
        boolean inStr = false, inChar = false;
        for (int i = 0; i < blank.length(); i++){
            char c = blank.charAt(i);
            if(!inStr && !inChar && c == '"'){
                inStr = true;
                continue;
            }
            if(!inStr && !inChar && c == '\''){
                inChar = true;
                continue;
            }
            if (inStr|| inChar){
                if(c == '\\'){
                    i++;
                    continue;
                }
                if(inStr && c == '"'){
                    inStr = false;
                    continue;
                }
                if (inChar && c == '\''){
                    inChar = false;
                    continue;
                }
                blank.setCharAt(i, ' ');
            }
        }
        Set<String> result = new LinkedHashSet<>();
        Matcher m = Pattern.compile("[A-Za-z_$][A-Za-z0-9_$]*").matcher(blank);
        while (m.find()){
            if (!MAIN_WORDS.contains(m.group())){
                result.add(m.group());
            }
        }
        result.add(className);
        return result;
    }

    private static String findClassName(String code) {
        Matcher m = Pattern.compile("\\bclass\\s+([A-Za-z_$][A-Za-z0-9_$]*)").matcher(code);
        if (m.find()) return m.group(1);
        else return null;
    }

    private static String deleteComment(String source) {
        String regex = "//.*|/\\*(.|[\\r\\n])*?\\*/";
        return source.replaceAll(regex, "");
    }

}
