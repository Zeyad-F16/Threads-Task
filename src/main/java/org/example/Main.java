package org.example;

import java.util.Collections;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        List<String> allNames = new Vector<>();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 5; i++) {
            String fileName = "src/main/resources/txt" + i + ".txt";

            Runnable task = new FileReaderTask(fileName, allNames);

            executor.execute(task);
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.SECONDS);

        Collections.sort(allNames);

        for (String name : allNames) {
            System.out.println(name);
        }
    }
}