package DateAndTimeMethods;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class LocalTimeMethods {

    public static void main(String[] args) {

        // now() - Returns current time - LocalTime.now()
        LocalTime t1 = LocalTime.now();
        System.out.println("Current Time: " + t1);

        // of() - Creates time using hour, minute and second - LocalTime.of(10, 30, 45)
        LocalTime t2 = LocalTime.of(10, 30, 45);
        System.out.println("Created Time: " + t2);

        // parse() - Converts String into LocalTime - LocalTime.parse("10:30:45")
        LocalTime t3 = LocalTime.parse("10:30:45");
        System.out.println("Parsed Time: " + t3);

        // getHour() - Returns hour - time.getHour()
        System.out.println("Hour: " + t2.getHour());

        // getMinute() - Returns minute - time.getMinute()
        System.out.println("Minute: " + t2.getMinute());

        // getSecond() - Returns second - time.getSecond()
        System.out.println("Second: " + t2.getSecond());

        // getNano() - Returns nanoseconds - time.getNano()
        System.out.println("Nanoseconds: " + t2.getNano());

        // plusHours() - Adds hours - time.plusHours(2)
        System.out.println("After 2 Hours: " + t2.plusHours(2));

        // plusMinutes() - Adds minutes - time.plusMinutes(30)
        System.out.println("After 30 Minutes: " + t2.plusMinutes(30));

        // plusSeconds() - Adds seconds - time.plusSeconds(20)
        System.out.println("After 20 Seconds: " + t2.plusSeconds(20));

        // plusNanos() - Adds nanoseconds - time.plusNanos(1000)
        System.out.println("After Nanoseconds: " + t2.plusNanos(1000));

        // minusHours() - Subtracts hours - time.minusHours(2)
        System.out.println("Before 2 Hours: " + t2.minusHours(2));

        // minusMinutes() - Subtracts minutes - time.minusMinutes(30)
        System.out.println("Before 30 Minutes: " + t2.minusMinutes(30));

        // minusSeconds() - Subtracts seconds - time.minusSeconds(20)
        System.out.println("Before 20 Seconds: " + t2.minusSeconds(20));

        // minusNanos() - Subtracts nanoseconds - time.minusNanos(1000)
        System.out.println("Before Nanoseconds: " + t2.minusNanos(1000));

        // withHour() - Changes hour - time.withHour(15)
        System.out.println("Updated Hour: " + t2.withHour(15));

        // withMinute() - Changes minute - time.withMinute(45)
        System.out.println("Updated Minute: " + t2.withMinute(45));

        // withSecond() - Changes second - time.withSecond(30)
        System.out.println("Updated Second: " + t2.withSecond(30));

        // withNano() - Changes nanoseconds - time.withNano(500)
        System.out.println("Updated Nanoseconds: " + t2.withNano(500));

        // isBefore() - Checks whether time is before another time - time.isBefore(t3)
        System.out.println("Is Before: " + t2.isBefore(t3));

        // isAfter() - Checks whether time is after another time - time.isAfter(t3)
        System.out.println("Is After: " + t2.isAfter(t3));

        // equals() - Checks whether two times are equal - time.equals(t3)
        System.out.println("Equals: " + t2.equals(t3));

        // compareTo() - Compares two times - time.compareTo(t3)
        System.out.println("CompareTo: " + t2.compareTo(t3));

        // isSupported() - Checks whether a time field or unit is supported - time.isSupported(ChronoUnit.HOURS)
        System.out.println("Supports Hours: " + t2.isSupported(ChronoUnit.HOURS));

        // truncatedTo() - Removes smaller time units - time.truncatedTo(ChronoUnit.MINUTES)
        System.out.println("Truncated Time: " + t2.truncatedTo(ChronoUnit.MINUTES));

        // format() - Converts time into formatted String - time.format(formatter)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a");
        System.out.println("Formatted Time: " + t2.format(formatter));

        // toSecondOfDay() - Returns seconds since midnight - time.toSecondOfDay()
        System.out.println("Seconds Of Day: " + t2.toSecondOfDay());

        // toNanoOfDay() - Returns nanoseconds since midnight - time.toNanoOfDay()
        System.out.println("Nanoseconds Of Day: " + t2.toNanoOfDay());

        // toString() - Converts time into String - time.toString()
        System.out.println("To String: " + t2.toString());

        // atDate() - Combines time with a date - time.atDate(LocalDate.of(2026, 12, 9))
        System.out.println("Time With Date: " +
                t2.atDate(java.time.LocalDate.of(2026, 12, 9)));

    }
}
