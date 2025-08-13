package com.assignment;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class WordFreq{

    public static void main(String[] args) {
        String inputFile = "C:\\Users\\Suraj\\eclipse-workspace\\java Assignment\\src\\input1.txt"; 
        String outputFile = "C:\\Users\\Suraj\\eclipse-workspace\\java Assignment\\src\\output1.txt"; 
        
       
        Map<String, Integer> wordFreqMap = new HashMap<>();

        try (BufferedReader read1 = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = read1.readLine()) != null) {
                String[] wrd = line.split("\\s+");
                for (String word : wrd) {
                   
                    word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
                    if (!word.isEmpty()) {
                       
                        wordFreqMap.put(word, wordFreqMap.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
            return;
        }

        
        try (BufferedWriter write1 = new BufferedWriter(new FileWriter(outputFile))) {
            for (Map.Entry<String, Integer> entry : wordFreqMap.entrySet()) {
                write1.write(entry.getKey() + ": " + entry.getValue());
                write1.newLine();
            }
            System.out.println("Word frequencies written to " + outputFile);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
