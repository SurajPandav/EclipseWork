package com.wipro.pattern;

public class StringOperations {

    public static void main(String[] args) {
        String str1 = "Suraj";
        String str2 = "Pandav";
        int substringLength = 3;

        String middleSubstring = extractMiddleSubstring(str1, str2, substringLength);
        System.out.println("Middle substring: " + middleSubstring);
    }

    public static String extractMiddleSubstring(String str1, String str2, int substringLength) {
        
        String concate = str1.concat(str2);

        
        String reversed = new StringBuilder(concate).reverse().toString();

        
        int reverselen = reversed.length();

        
        if (substringLength > reverselen) {
            throw new IllegalArgumentException("Substring length is larger than the concatenated string length");
        }

       
        int startIndex = (reverselen - substringLength) / 2;

       
        String middleSubstring = reversed.substring(startIndex, startIndex + substringLength);

        return middleSubstring;
    }
}
