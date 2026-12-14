package com.joyrajbongshi.datetimeapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.DayOfWeek;

public class Main {

    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println(date);
        System.out.println(time);
        System.out.println(dateTime);

        LocalDate plusDate = date.plusDays(5);
        System.out.println(plusDate);

        Month month = Month.DECEMBER;
        System.out.println(month);
        System.out.println(month.getValue());

        DayOfWeek day = DayOfWeek.WEDNESDAY;
        System.out.println(day.getValue());

        // plus hours, minutes and seconds from current time
        System.out.println(time.plusHours(2));
        System.out.println(time.plusMinutes(10));
        System.out.println(time.plusSeconds(100));

        // plus days, months, years from current date
        System.out.println(date.plusDays(10));
        System.out.println(date.plusMonths(2));
        System.out.println(date.plusYears(10));


        // change the year, month, day current date
        System.out.println(date.withYear(2033));
        System.out.println(date.withMonth(2));
        System.out.println(date.withDayOfMonth(20));

    }
}
