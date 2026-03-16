package com.example;

import java.io.FileWriter;
import java.io.IOException;

public class Storage {
    public static void writeToFile(String content) {
        try {
        } catch(IOException e) {
            System.out.println("Hiba! A file nem írható");
            System.err.println(e.getMessage());
        }

    }
    public static void tryWriteFile(String content) throws IOException {
        FileWriter fileWriter = new FileWriter("adat.txt");
        fileWriter.write(content);
        fileWriter.close();
    }
}
