
package DateAndTimeMethods;

import java.time.LocalDate;
import java.time.Month;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;

public class LocalDateMethods {

    public static void main(String[] args) {

        // now() - Returns current date - LocalDate.now()
        LocalDate d1 = LocalDate.now();
        System.out.println("Current Date: " + d1);

        // of() - Creates a date using year, month and day - LocalDate.of(2026, 12, 9)
        LocalDate d2 = LocalDate.of(2026, 12, 9);
        System.out.println("Created Date: " + d2);

        // parse() - Converts String into LocalDate - LocalDate.parse("2026-12-09")
        LocalDate d3 = LocalDate.parse("2026-12-09");
        System.out.println("Parsed Date: " + d3);

        // getYear() - Returns year - date.getYear()
        System.out.println("Year: " + d2.getYear());

        // getMonth() - Returns month as Month enum - date.getMonth()
        System.out.println("Month: " + d2.getMonth());

        // getMonthValue() - Returns month as number from 1 to 12 - date.getMonthValue()
        System.out.println("Month Value: " + d2.getMonthValue());

        // getDayOfMonth() - Returns day of month - date.getDayOfMonth()
        System.out.println("Day Of Month: " + d2.getDayOfMonth());

        // getDayOfWeek() - Returns day of week - date.getDayOfWeek()
        System.out.println("Day Of Week: " + d2.getDayOfWeek());

        // getDayOfYear() - Returns day number in the year - date.getDayOfYear()
        System.out.println("Day Of Year: " + d2.getDayOfYear());

        // isLeapYear() - Checks whether the year is a leap year - date.isLeapYear()
        System.out.println("Leap Year: " + d2.isLeapYear());

        // lengthOfMonth() - Returns number of days in the month - date.lengthOfMonth()
        System.out.println("Days In Month: " + d2.lengthOfMonth());

        // lengthOfYear() - Returns 365 or 366 days - date.lengthOfYear()
        System.out.println("Days In Year: " + d2.lengthOfYear());

        // plusDays() - Adds days to date - date.plusDays(5)
        System.out.println("After 5 Days: " + d2.plusDays(5));

        // plusWeeks() - Adds weeks to date - date.plusWeeks(2)
        System.out.println("After 2 Weeks: " + d2.plusWeeks(2));

        // plusMonths() - Adds months to date - date.plusMonths(2)
        System.out.println("After 2 Months: " + d2.plusMonths(2));

        // plusYears() - Adds years to date - date.plusYears(1)
        System.out.println("After 1 Year: " + d2.plusYears(1));

        // minusDays() - Subtracts days from date - date.minusDays(5)
        System.out.println("Before 5 Days: " + d2.minusDays(5));

        // minusWeeks() - Subtracts weeks from date - date.minusWeeks(2)
        System.out.println("Before 2 Weeks: " + d2.minusWeeks(2));

        // minusMonths() - Subtracts months from date - date.minusMonths(2)
        System.out.println("Before 2 Months: " + d2.minusMonths(2));

        // minusYears() - Subtracts years from date - date.minusYears(1)
        System.out.println("Before 1 Year: " + d2.minusYears(1));

        // withYear() - Changes year - date.withYear(2027)
        System.out.println("Updated Year: " + d2.withYear(2027));

        // withMonth() - Changes month - date.withMonth(6)
        System.out.println("Updated Month: " + d2.withMonth(6));

        // withDayOfMonth() - Changes day of month - date.withDayOfMonth(15)
        System.out.println("Updated Day: " + d2.withDayOfMonth(15));

        // withDayOfYear() - Changes day of year - date.withDayOfYear(100)
        System.out.println("Updated Day Of Year: " + d2.withDayOfYear(100));

        // isBefore() - Checks whether date is before another date - date.isBefore(d3)
        System.out.println("Is Before: " + d2.isBefore(d3));

        // isAfter() - Checks whether date is after another date - date.isAfter(d3)
        System.out.println("Is After: " + d2.isAfter(d3));

        // isEqual() - Checks whether two dates represent the same date - date.isEqual(d3)
        System.out.println("Is Equal: " + d2.isEqual(d3));

        // equals() - Checks whether two LocalDate objects are equal - date.equals(d3)
        System.out.println("Equals: " + d2.equals(d3));

        // compareTo() - Compares two dates and returns negative, zero or positive - date.compareTo(d3)
        System.out.println("CompareTo: " + d2.compareTo(d3));

        // format() - Converts date into formatted String - date.format(formatter)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Formatted Date: " + d2.format(formatter));

        // atStartOfDay() - Combines date with midnight time - date.atStartOfDay()
        System.out.println("Start Of Day: " + d2.atStartOfDay());

        // atTime() - Combines date with specified time - date.atTime(10, 30)
        System.out.println("Date With Time: " + d2.atTime(10, 30));

        // with() - Adjusts date using a specified field or adjuster - date.with(TemporalAdjusters.lastDayOfMonth())
        System.out.println("Last Day Of Month: " +
                d2.with(java.time.temporal.TemporalAdjusters.lastDayOfMonth()));

        // toString() - Converts date into String - date.toString()
        System.out.println("To String: " + d2.toString());

        // toEpochDay() - Returns number of days since 1970-01-01 - date.toEpochDay()
        System.out.println("Epoch Day: " + d2.toEpochDay());

    }
}
