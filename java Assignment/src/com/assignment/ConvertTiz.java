package com.assignment;

  import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ConvertTiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the time (HH:mm:ss): ");
        String timeString = scanner.nextLine();

       
        System.out.print("Enter the timezone of the original time: ");
        String originalTimezone = scanner.nextLine();

       
        System.out.print("Enter the timezone to convert to: ");
        String targetTimezone = scanner.nextLine();

        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        try {
            
            LocalDateTime localTime = LocalDateTime.parse(timeString, formatter);

          
            ZonedDateTime originalZonedDateTime = ZonedDateTime.of(localTime, ZoneId.of(originalTimezone));

   
            ZonedDateTime targetZonedDateTime = originalZonedDateTime.withZoneSameInstant(ZoneId.of(targetTimezone));

       
            String convertedTime = targetZonedDateTime.format(formatter);

            
            System.out.println("Converted time: " + convertedTime + " (" + targetTimezone + ")");
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }
}
