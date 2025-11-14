package com.practice;
import java.time.*;
import java.time.format.*;
//import java.time.format.DateTimeFormatter;

public class DateTimeExample {
    public static void main(String[] args) {
        // Current date and time
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();

        // Specific date and time
        LocalDate specificDate = LocalDate.of(2025, 5, 16);
        LocalTime specificTime = LocalTime.of(10, 30);
        LocalDateTime specificDateTime = LocalDateTime.of(2025, 5, 16, 10, 30);

        // Printing
        System.out.println("Current Date: " + date);
        System.out.println("Current Time: " + time);
        System.out.println("Current Date-Time: " + dateTime);
        System.out.println("Specific Date-Time: " + specificDateTime);
        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:MM:SS");
        
        ZonedDateTime indiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("Formatted Date-Time: " + now.format(formatter));
       
        System.out.println("Current Time in India: " + indiaTime);
    }
}


