package DateAndTimeMethods;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class LocalDateTimeMethods {

    public static void main(String[] args) {

        // now() - Returns current date and time - LocalDateTime.now()
        LocalDateTime dt1 = LocalDateTime.now();
        System.out.println("Current DateTime: " + dt1);

        // of() - Creates date and time - LocalDateTime.of(2026, 12, 9, 10, 30, 45)
        LocalDateTime dt2 = LocalDateTime.of(2026, 12, 9, 10, 30, 45);
        System.out.println("Created DateTime: " + dt2);

        // parse() - Converts String into LocalDateTime - LocalDateTime.parse("2026-12-09T10:30:45")
        LocalDateTime dt3 = LocalDateTime.parse("2026-12-09T10:30:45");
        System.out.println("Parsed DateTime: " + dt3);

        // getYear() - Returns year - dateTime.getYear()
        System.out.println("Year: " + dt2.getYear());

        // getMonth() - Returns month name - dateTime.getMonth()
        System.out.println("Month: " + dt2.getMonth());

        // getMonthValue() - Returns month number - dateTime.getMonthValue()
        System.out.println("Month Value: " + dt2.getMonthValue());

        // getDayOfMonth() - Returns day of month - dateTime.getDayOfMonth()
        System.out.println("Day Of Month: " + dt2.getDayOfMonth());

        // getDayOfWeek() - Returns weekday - dateTime.getDayOfWeek()
        System.out.println("Day Of Week: " + dt2.getDayOfWeek());

        // getDayOfYear() - Returns day number in year - dateTime.getDayOfYear()
        System.out.println("Day Of Year: " + dt2.getDayOfYear());

        // getHour() - Returns hour - dateTime.getHour()
        System.out.println("Hour: " + dt2.getHour());

        // getMinute() - Returns minute - dateTime.getMinute()
        System.out.println("Minute: " + dt2.getMinute());

        // getSecond() - Returns second - dateTime.getSecond()
        System.out.println("Second: " + dt2.getSecond());

        // getNano() - Returns nanoseconds - dateTime.getNano()
        System.out.println("Nanoseconds: " + dt2.getNano());

        // toLocalDate() - Extracts date only - dateTime.toLocalDate()
        LocalDate date = dt2.toLocalDate();
        System.out.println("Local Date: " + date);

        // toLocalTime() - Extracts time only - dateTime.toLocalTime()
        LocalTime time = dt2.toLocalTime();
        System.out.println("Local Time: " + time);

        // plusYears() - Adds years - dateTime.plusYears(1)
        System.out.println("After 1 Year: " + dt2.plusYears(1));

        // plusMonths() - Adds months - dateTime.plusMonths(2)
        System.out.println("After 2 Months: " + dt2.plusMonths(2));

        // plusWeeks() - Adds weeks - dateTime.plusWeeks(2)
        System.out.println("After 2 Weeks: " + dt2.plusWeeks(2));

        // plusDays() - Adds days - dateTime.plusDays(5)
        System.out.println("After 5 Days: " + dt2.plusDays(5));

        // plusHours() - Adds hours - dateTime.plusHours(2)
        System.out.println("After 2 Hours: " + dt2.plusHours(2));

        // plusMinutes() - Adds minutes - dateTime.plusMinutes(30)
        System.out.println("After 30 Minutes: " + dt2.plusMinutes(30));

        // plusSeconds() - Adds seconds - dateTime.plusSeconds(20)
        System.out.println("After 20 Seconds: " + dt2.plusSeconds(20));

        // plusNanos() - Adds nanoseconds - dateTime.plusNanos(1000)
        System.out.println("After Nanoseconds: " + dt2.plusNanos(1000));

        // minusYears() - Subtracts years - dateTime.minusYears(1)
        System.out.println("Before 1 Year: " + dt2.minusYears(1));

        // minusMonths() - Subtracts months - dateTime.minusMonths(2)
        System.out.println("Before 2 Months: " + dt2.minusMonths(2));

        // minusWeeks() - Subtracts weeks - dateTime.minusWeeks(2)
        System.out.println("Before 2 Weeks: " + dt2.minusWeeks(2));

        // minusDays() - Subtracts days - dateTime.minusDays(5)
        System.out.println("Before 5 Days: " + dt2.minusDays(5));

        // minusHours() - Subtracts hours - dateTime.minusHours(2)
        System.out.println("Before 2 Hours: " + dt2.minusHours(2));

        // minusMinutes() - Subtracts minutes - dateTime.minusMinutes(30)
        System.out.println("Before 30 Minutes: " + dt2.minusMinutes(30));

        // minusSeconds() - Subtracts seconds - dateTime.minusSeconds(20)
        System.out.println("Before 20 Seconds: " + dt2.minusSeconds(20));

        // minusNanos() - Subtracts nanoseconds - dateTime.minusNanos(1000)
        System.out.println("Before Nanoseconds: " + dt2.minusNanos(1000));

        // withYear() - Changes year - dateTime.withYear(2027)
        System.out.println("Updated Year: " + dt2.withYear(2027));

        // withMonth() - Changes month - dateTime.withMonth(6)
        System.out.println("Updated Month: " + dt2.withMonth(6));

        // withDayOfMonth() - Changes day - dateTime.withDayOfMonth(15)
        System.out.println("Updated Day: " + dt2.withDayOfMonth(15));

        // withHour() - Changes hour - dateTime.withHour(15)
        System.out.println("Updated Hour: " + dt2.withHour(15));

        // withMinute() - Changes minute - dateTime.withMinute(45)
        System.out.println("Updated Minute: " + dt2.withMinute(45));

        // withSecond() - Changes second - dateTime.withSecond(30)
        System.out.println("Updated Second: " + dt2.withSecond(30));

        // withNano() - Changes nanoseconds - dateTime.withNano(500)
        System.out.println("Updated Nanoseconds: " + dt2.withNano(500));

        // isBefore() - Checks whether date and time are earlier - dateTime.isBefore(dt3)
        System.out.println("Is Before: " + dt2.isBefore(dt3));

        // isAfter() - Checks whether date and time are later - dateTime.isAfter(dt3)
        System.out.println("Is After: " + dt2.isAfter(dt3));

        // isEqual() - Checks whether two date-times represent the same date and time - dateTime.isEqual(dt3)
        System.out.println("Is Equal: " + dt2.isEqual(dt3));

        // equals() - Checks whether two objects are equal - dateTime.equals(dt3)
        System.out.println("Equals: " + dt2.equals(dt3));

        // compareTo() - Compares two date-times - dateTime.compareTo(dt3)
        System.out.println("CompareTo: " + dt2.compareTo(dt3));

        // format() - Converts date and time into formatted String - dateTime.format(formatter)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");
        System.out.println("Formatted DateTime: " + dt2.format(formatter));

        // truncatedTo() - Removes smaller time units - dateTime.truncatedTo(ChronoUnit.MINUTES)
        System.out.println("Truncated DateTime: " + dt2.truncatedTo(ChronoUnit.MINUTES));

        // toLocalDate() - Extracts LocalDate from LocalDateTime - dateTime.toLocalDate()
        System.out.println("Extracted Date: " + dt2.toLocalDate());

        // toLocalTime() - Extracts LocalTime from LocalDateTime - dateTime.toLocalTime()
        System.out.println("Extracted Time: " + dt2.toLocalTime());

        // toString() - Converts date and time into String - dateTime.toString()
        System.out.println("To String: " + dt2.toString());

        // toEpochSecond() - Converts date-time into epoch seconds using a time zone - dateTime.toEpochSecond(offset)
        System.out.println("Epoch Seconds: " +
                dt2.toEpochSecond(java.time.ZoneOffset.UTC));

        // toInstant() - Converts date-time into Instant using a time zone - dateTime.toInstant(offset)
        System.out.println("Instant: " +
                dt2.toInstant(java.time.ZoneOffset.UTC));

        // atZone() - Combines date-time with a time zone - dateTime.atZone(ZoneId.systemDefault())
        System.out.println("Zoned DateTime: " +
                dt2.atZone(java.time.ZoneId.systemDefault()));

    }
}
