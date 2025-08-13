package com.wipro.pattern;

import java.util.ArrayList;
import java.util.List;

public class RabinKarp {

    public static void main(String[] args) {
        String text = "CNHOAAPN";
        String pattern = "HOAAP";
        List<Integer> matches = search(pattern, text);
        if (matches.isEmpty()) {
            System.out.println("Pattern not found in the text.");
        } else {
            System.out.println("Pattern found at indices: " + matches);
        }
    }

    public static List<Integer> search(String pattern, String text) {
        List<Integer> matches = new ArrayList<>();
        int prime = 101; // A prime number
        int patternLength = pattern.length();
        int textLength = text.length();

        int patternHash = calculateHash(pattern, patternLength, prime);
        int textHash = calculateHash(text, patternLength, prime);

        for (int i = 0; i <= textLength - patternLength; i++) {
            if (patternHash == textHash && checkEquals(pattern, text, i)) {
                matches.add(i);
            }
            if (i < textLength - patternLength) {
                textHash = recalculateHash(text, i, patternLength, textHash, prime);
            }
        }
        return matches;
    }

    public static int calculateHash(String str, int length, int prime) {
        int hash = 0;
        for (int i = 0; i < length; i++) {
            hash += str.charAt(i) * Math.pow(prime, i);
        }
        return hash;
    }

    public static int recalculateHash(String text, int oldIndex, int patternLength, int oldHash, int prime) {
        int newHash = oldHash - text.charAt(oldIndex);
        newHash /= prime;
        newHash += text.charAt(oldIndex + patternLength) * Math.pow(prime, patternLength - 1);
        return newHash;
    }

    public static boolean checkEquals(String pattern, String text, int startIndex) {
        for (int i = 0; i < pattern.length(); i++) {
            if (pattern.charAt(i) != text.charAt(startIndex + i)) {
                return false;
            }
        }
        return true;
    }
}
