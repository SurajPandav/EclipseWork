package com.wipro.pattern;

import java.util.ArrayList;
import java.util.List;

public class Kmp{

    public static void main(String[] args) {
        String text = "IUHFCBANFGFKJ";
        String pattern = "CBANFG";
        List<Integer> matches = KMP(pattern, text);
        if (matches.isEmpty()) {
            System.out.println("Pattern not found in the text.");
        } else {
            System.out.println("Pattern found at indices: " + matches);
        }
    }

    public static List<Integer> KMP(String pattern, String text) {
        List<Integer> matches = new ArrayList<>();
        int[] lps = computeLPSArray(pattern);
        int i = 0; 
        int j = 0; 
        int textLength = text.length();
        int patternLength = pattern.length();

        while (i < textLength) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }
            if (j == patternLength) {
                matches.add(i - j);
                j = lps[j - 1];
            } else if (i < textLength && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        return matches;
    }

    public static int[] computeLPSArray(String pattern) {
        int patternLength = pattern.length();
        int[] lps = new int[patternLength];
        int len = 0; 

        lps[0] = 0; 
        int i = 1;

        while (i < patternLength) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = len;
                    i++;
                }
            }
        }
        return lps;
    }
}
