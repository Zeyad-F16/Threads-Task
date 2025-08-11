package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class FileReaderTask implements Runnable {

    private String fileName;
    private List<String> allNames;

    public FileReaderTask(String fileName, List<String> allNames) {
        this.fileName = fileName;
        this.allNames = allNames;
    }

    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                allNames.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
