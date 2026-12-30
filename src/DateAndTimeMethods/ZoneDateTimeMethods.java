
package DateAndTimeMethods;

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ZoneDateTimeMethods {

    public static void main(String[] args) {

        // now() - Returns current date and time with system timezone - ZonedDateTime.now()
        ZonedDateTime z1 = ZonedDateTime.now();
        System.out.println("Current Zoned DateTime: " + z1);

        // now() - Returns current date and time for specified timezone - ZonedDateTime.now(ZoneId.of("Asia/Kolkata"))
        ZonedDateTime z2 = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("Kolkata DateTime: " + z2);

        // of() - Creates date, time and timezone - ZonedDateTime.of(2026, 12, 9, 10, 30, 0, 0, ZoneId.of("Asia/Kolkata"))
        ZonedDateTime z3 = ZonedDateTime.of(
                2026, 12, 9, 10, 30, 0, 0,
                ZoneId.of("Asia/Kolkata"));
        System.out.println("Created ZonedDateTime: " + z3);

        // parse() - Converts String into ZonedDateTime - ZonedDateTime.parse("2026-12-09T10:30+05:30[Asia/Kolkata]")
        ZonedDateTime z4 = ZonedDateTime.parse(
                "2026-12-09T10:30+05:30[Asia/Kolkata]");
        System.out.println("Parsed DateTime: " + z4);

        // getYear() - Returns year - dateTime.getYear()
        System.out.println("Year: " + z3.getYear());

        // getMonth() - Returns month - dateTime.getMonth()
        System.out.println("Month: " + z3.getMonth());

        // getDayOfMonth() - Returns day - dateTime.getDayOfMonth()
        System.out.println("Day: " + z3.getDayOfMonth());

        // getHour() - Returns hour - dateTime.getHour()
        System.out.println("Hour: " + z3.getHour());

        // getMinute() - Returns minute - dateTime.getMinute()
        System.out.println("Minute: " + z3.getMinute());

        // getSecond() - Returns second - dateTime.getSecond()
        System.out.println("Second: " + z3.getSecond());

        // getZone() - Returns timezone - dateTime.getZone()
        System.out.println("Zone: " + z3.getZone());

        // getOffset() - Returns UTC offset - dateTime.getOffset()
        System.out.println("Offset: " + z3.getOffset());

        // plusDays() - Adds days - dateTime.plusDays(5)
        System.out.println("After 5 Days: " + z3.plusDays(5));

        // plusHours() - Adds hours - dateTime.plusHours(2)
        System.out.println("After 2 Hours: " + z3.plusHours(2));

        // minusDays() - Subtracts days - dateTime.minusDays(5)
        System.out.println("Before 5 Days: " + z3.minusDays(5));

        // minusHours() - Subtracts hours - dateTime.minusHours(2)
        System.out.println("Before 2 Hours: " + z3.minusHours(2));

        // withZoneSameInstant() - Changes timezone while preserving the same instant - dateTime.withZoneSameInstant(ZoneId.of("Europe/London"))
        System.out.println("London Time: " +
                z3.withZoneSameInstant(ZoneId.of("Europe/London")));

        // withZoneSameLocal() - Changes timezone while keeping local date and time - dateTime.withZoneSameLocal(ZoneId.of("Europe/London"))
        System.out.println("Same Local Time: " +
                z3.withZoneSameLocal(ZoneId.of("Europe/London")));

        // withYear() - Changes year - dateTime.withYear(2027)
        System.out.println("Updated Year: " + z3.withYear(2027));

        // withMonth() - Changes month - dateTime.withMonth(6)
        System.out.println("Updated Month: " + z3.withMonth(6));

        // withHour() - Changes hour - dateTime.withHour(15)
        System.out.println("Updated Hour: " + z3.withHour(15));

        // withMinute() - Changes minute - dateTime.withMinute(45)
        System.out.println("Updated Minute: " + z3.withMinute(45));

        // withSecond() - Changes second - dateTime.withSecond(30)
        System.out.println("Updated Second: " + z3.withSecond(30));

        // toLocalDate() - Extracts date - dateTime.toLocalDate()
        System.out.println("Local Date: " + z3.toLocalDate());

        // toLocalTime() - Extracts time - dateTime.toLocalTime()
        System.out.println("Local Time: " + z3.toLocalTime());

        // toLocalDateTime() - Extracts date and time without timezone - dateTime.toLocalDateTime()
        System.out.println("Local DateTime: " + z3.toLocalDateTime());

        // toInstant() - Converts into Instant - dateTime.toInstant()
        System.out.println("Instant: " + z3.toInstant());

        // toEpochSecond() - Returns seconds since 1970-01-01 UTC - dateTime.toEpochSecond()
        System.out.println("Epoch Seconds: " + z3.toEpochSecond());

        // isBefore() - Checks whether date-time is before another - dateTime.isBefore(z4)
        System.out.println("Is Before: " + z3.isBefore(z4));

        // isAfter() - Checks whether date-time is after another - dateTime.isAfter(z4)
        System.out.println("Is After: " + z3.isAfter(z4));

        // isEqual() - Checks whether two date-times represent the same instant - dateTime.isEqual(z4)
        System.out.println("Is Equal: " + z3.isEqual(z4));

        // format() - Formats date-time into String - dateTime.format(formatter)
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a z");
        System.out.println("Formatted: " + z3.format(formatter));

        // withFixedOffsetZone() - Changes to fixed offset timezone - dateTime.withFixedOffsetZone()
        System.out.println("Fixed Offset Zone: " + z3.withFixedOffsetZone());

        // toString() - Converts date-time into String - dateTime.toString()
        System.out.println("To String: " + z3.toString());

    }
}
