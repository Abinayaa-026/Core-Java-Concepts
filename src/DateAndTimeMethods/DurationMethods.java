package DateAndTimeMethods;

import java.time.Duration;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class DurationMethods {

    public static void main(String[] args) {

        LocalTime startTime = LocalTime.of(10, 0, 0);
        LocalTime endTime = LocalTime.of(12, 30, 0);

        // between() - Calculates difference between two times - Duration.between(startTime, endTime)
        Duration d1 = Duration.between(startTime, endTime);
        System.out.println("Duration: " + d1);

        // ofDays() - Creates duration using days - Duration.ofDays(2)
        System.out.println("Days: " + Duration.ofDays(2));

        // ofHours() - Creates duration using hours - Duration.ofHours(5)
        System.out.println("Hours: " + Duration.ofHours(5));

        // ofMinutes() - Creates duration using minutes - Duration.ofMinutes(30)
        System.out.println("Minutes: " + Duration.ofMinutes(30));

        // ofSeconds() - Creates duration using seconds - Duration.ofSeconds(60)
        System.out.println("Seconds: " + Duration.ofSeconds(60));

        // ofMillis() - Creates duration using milliseconds - Duration.ofMillis(1000)
        System.out.println("Milliseconds: " + Duration.ofMillis(1000));

        // ofNanos() - Creates duration using nanoseconds - Duration.ofNanos(1000)
        System.out.println("Nanoseconds: " + Duration.ofNanos(1000));

        // toDays() - Returns total days - duration.toDays()
        System.out.println("Total Days: " + d1.toDays());

        // toHours() - Returns total hours - duration.toHours()
        System.out.println("Total Hours: " + d1.toHours());

        // toMinutes() - Returns total minutes - duration.toMinutes()
        System.out.println("Total Minutes: " + d1.toMinutes());

        // toSeconds() - Returns total seconds - duration.toSeconds()
        System.out.println("Total Seconds: " + d1.toSeconds());

        // toMillis() - Returns total milliseconds - duration.toMillis()
        System.out.println("Total Milliseconds: " + d1.toMillis());

        // toNanos() - Returns total nanoseconds - duration.toNanos()
        System.out.println("Total Nanoseconds: " + d1.toNanos());

        // toHoursPart() - Returns remaining hours part after full days - duration.toHoursPart()
        System.out.println("Hours Part: " + d1.toHoursPart());

        // toMinutesPart() - Returns remaining minutes part after full hours - duration.toMinutesPart()
        System.out.println("Minutes Part: " + d1.toMinutesPart());

        // toSecondsPart() - Returns remaining seconds part - duration.toSecondsPart()
        System.out.println("Seconds Part: " + d1.toSecondsPart());

        // plusHours() - Adds hours - duration.plusHours(2)
        System.out.println("Plus Hours: " + d1.plusHours(2));

        // plusMinutes() - Adds minutes - duration.plusMinutes(30)
        System.out.println("Plus Minutes: " + d1.plusMinutes(30));

        // plusSeconds() - Adds seconds - duration.plusSeconds(60)
        System.out.println("Plus Seconds: " + d1.plusSeconds(60));

        // minusHours() - Subtracts hours - duration.minusHours(1)
        System.out.println("Minus Hours: " + d1.minusHours(1));

        // minusMinutes() - Subtracts minutes - duration.minusMinutes(30)
        System.out.println("Minus Minutes: " + d1.minusMinutes(30));

        // multipliedBy() - Multiplies duration - duration.multipliedBy(2)
        System.out.println("Multiplied Duration: " + d1.multipliedBy(2));

        // dividedBy() - Divides duration - duration.dividedBy(2)
        System.out.println("Divided Duration: " + d1.dividedBy(2));

        // negated() - Reverses duration - duration.negated()
        System.out.println("Negated Duration: " + d1.negated());

        // abs() - Returns absolute duration - duration.abs()
        System.out.println("Absolute Duration: " + d1.negated().abs());

        // isZero() - Checks zero duration - duration.isZero()
        System.out.println("Is Zero: " + d1.isZero());

        // isNegative() - Checks negative duration - duration.isNegative()
        System.out.println("Is Negative: " + d1.isNegative());

        // truncatedTo() - Removes smaller time units - duration.truncatedTo(ChronoUnit.HOURS)
        System.out.println("Truncated Duration: " + d1.truncatedTo(ChronoUnit.HOURS));

        // addTo() - Adds duration to date-time - duration.addTo(dateTime)
        LocalDateTime dateTime = LocalDateTime.of(2026, 12, 9, 10, 0);
        System.out.println("Add To DateTime: " + d1.addTo(dateTime));

        // subtractFrom() - Subtracts duration from date-time - duration.subtractFrom(dateTime)
        System.out.println("Subtract From DateTime: " + d1.subtractFrom(dateTime));
    }
}
