package prac19.task2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Practicum {

    public static void main(String[] args) throws IOException {
        Map<String, Integer> frequencyMap = new HashMap<>();

        try (FileReader reader = new FileReader("src/prac19/task2/result.txt");
             BufferedReader br = new BufferedReader(reader)) {

            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    frequencyMap.merge(line.trim(), 1, Integer::sum);
                }
            }
        }

        frequencyMap.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}