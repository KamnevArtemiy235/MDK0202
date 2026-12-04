package prac19.task3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Practicum {

    public static void main(String[] args) {
        String inputFile = "src/prac19/task3/words.txt";
        String outputDir = "src/prac19/task3/teams";

        try {
            List<String> words = readWords(inputFile);
            if (words.isEmpty()) {
                System.out.println("Файл со словами пуст.");
                return;
            }

            int teamCount = 3;
            Map<Integer, List<String>> distribution = distributeWords(words, teamCount);
            writeDistribution(distribution, outputDir);

            System.out.println("Слова успешно распределены по командам.");
            distribution.forEach((team, ws) -> 
                System.out.println("Команда " + team + ": " + ws.size() + " слов"));
        } catch (IOException e) {
            System.out.println("Ошибка при работе с файлами: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static List<String> readWords(String fileName) throws IOException {
        List<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    words.add(line.trim());
                }
            }
        }
        return words;
    }

    private static Map<Integer, List<String>> distributeWords(List<String> words, int teamCount) {
        Map<Integer, List<String>> distribution = new HashMap<>();
        for (int i = 1; i <= teamCount; i++) {
            distribution.put(i, new ArrayList<>());
        }

        List<String> shuffled = new ArrayList<>(words);
        Collections.shuffle(shuffled);

        for (int i = 0; i < shuffled.size(); i++) {
            int team = (i % teamCount) + 1;
            distribution.get(team).add(shuffled.get(i));
        }

        return distribution;
    }

    private static void writeDistribution(Map<Integer, List<String>> distribution, String outputDir) throws IOException {
        java.nio.file.Files.createDirectories(java.nio.file.Paths.get(outputDir));

        for (Map.Entry<Integer, List<String>> entry : distribution.entrySet()) {
            String fileName = outputDir + "/team" + entry.getKey() + ".txt";
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
                for (String word : entry.getValue()) {
                    bw.write(word);
                    bw.newLine();
                }
            }
        }
    }
}