package com.assignment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class DateDiff {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

      
        System.out.print("Enter the first date (YYYY-MM-DD): ");
        String dateString1 = scanner.nextLine();

        
        System.out.print("Enter the second date (YYYY-MM-DD): ");
        String dateString2 = scanner.nextLine();

       
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try {
         
            LocalDate date1 = LocalDate.parse(dateString1, formatter);
            LocalDate date2 = LocalDate.parse(dateString2, formatter);

          
            long daysBetween = ChronoUnit.DAYS.between(date1, date2);

            
            System.out.println("Number of days between " + date1 + " and " + date2 + ": " + daysBetween);
        } catch (Exception e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD format.");
        }
    }
}
