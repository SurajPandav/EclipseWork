package com.wipro.pattern;

public class BoyerMoore {

    public static void main(String[] args) {
        String text = "CNHOAAPNUDHSFIFNHSJNVNSNV";
        String pattern = "HOAAP";
        int lastOccurrenceIndex = findLastOccurrence(text, pattern);
        if (lastOccurrenceIndex == -1) {
            System.out.println("Substring not found in the text.");
        } else {
            System.out.println("Last occurrence found at index: " + lastOccurrenceIndex);
        }
    }

    public static int findLastOccurrence(String text, String pattern) {
        int[] last = preprocessLast(pattern);

        int textLength = text.length();
        int patternLength = pattern.length();
        int i = patternLength - 1; 
        int j = patternLength - 1; 

        while (i < textLength) {
            if (pattern.charAt(j) == text.charAt(i)) {
                if (j == 0) {
                    return i; 
                }
                i--;
                j--;
            } else {
                
                i += patternLength - Math.min(j, 1 + last[text.charAt(i)]);
                j = patternLength - 1;
            }
        }
        return -1; 
    }

    public static int[] preprocessLast(String pattern) {
        int[] last = new int[256]; 

        for (int i = 0; i < last.length; i++) {
            last[i] = -1; 
        }

        for (int i = 0; i < pattern.length(); i++) {
            last[pattern.charAt(i)] = i;
        }

        return last;
    }
}
