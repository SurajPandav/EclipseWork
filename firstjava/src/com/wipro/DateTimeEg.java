package com.wipro;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.Year;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;

public class DateTimeEg {

	public static void main(String[] args) {
		//Local Date
		LocalDate localDate = LocalDate.now();
		System.out.println("Local Date :" + localDate);
		
		LocalDate cDate = LocalDate.of(2024, Month.MAY, 21);
		System.out.println("Custom Date  : " + cDate);
		//Local Time
		LocalTime localTime = LocalTime.now();
		System.out.println("Local Time :" + localTime);
		
		LocalTime cTime = LocalTime.of(15,29,45);
		System.out.println("Custom Time :" + cTime);
		//LocalDateTime
		LocalDateTime ldt = LocalDateTime.now();
		System.out.println("Local Date and Time :" + ldt);
		
		LocalDateTime cldt = LocalDateTime.of(2024, Month.MAY, 21,16,29,45);
		System.out.println("Local Date and Time :" + cldt);
		
		ZonedDateTime zdt = ZonedDateTime.now();
		System.out.println("Zoned  Date and Time :" + zdt);
		
		ZonedDateTime zdt1 = ZonedDateTime.of(cldt,ZoneId.of("Asia/Kolkata"));
		System.out.println("Zoned Date and Time :" + zdt1);
		
		Period period = Period.between(localDate, cDate);
		System.out.println(period.getDays()+ " " +period.getMonths() + " " + period.getYears());
		
		
		Duration duration = Duration.between(localTime, cTime);
		System.out.println(duration.toHours()+ " " +duration.toMinutes() + " " + duration.toNanos());
		
		DateTimeFormatter  dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy h:m:s");
		String fDate = ldt.format(dtf);
		System.out.println("Formatted Date : " + fDate);
	
		checkDate(cDate);
		int year =2024;
		System.out.println(Year.isLeap(year));
		
		System.out.println(localDate.minusMonths(2));
		
		//TemporalAdjusters - class  available in java.time.temporal
		System.out.println("firstDayOfMonth :"+ localDate.with(TemporalAdjusters.firstDayOfMonth()));
		System.out.println("firstDayOfNextMonth :"+localDate.with(TemporalAdjusters.firstDayOfNextMonth()));
		System.out.println("firstDayOfNextYear :"+localDate.with(TemporalAdjusters.firstDayOfNextYear()));
		System.out.println("lastInMonth :" +localDate.with(TemporalAdjusters.lastInMonth(DayOfWeek.TUESDAY)));
		System.out.println("previous :"+localDate.with(TemporalAdjusters.previous(DayOfWeek.TUESDAY)));
		
		
	}
	
	public static void checkDate(LocalDate ld) {
		LocalDate today = LocalDate.now();
		
		if(ld.isBefore(today)) {
			System.out.println(ld + " is before today");
		}else if(ld.isAfter(today)) {
			System.out.println(ld + " is after today");
		}else {
			System.out.println(ld + " is today");
		}
	}

}
