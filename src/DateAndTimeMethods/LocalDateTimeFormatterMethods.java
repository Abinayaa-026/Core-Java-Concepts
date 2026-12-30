package DateAndTimeMethods;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class LocalDateTimeFormatterMethods {

    public static void main(String[] args) {

        LocalDate date = LocalDate.of(2026, 12, 9);
        LocalTime time = LocalTime.of(10, 30, 45);
        LocalDateTime dateTime = LocalDateTime.of(2026, 12, 9, 10, 30, 45);

        // ofPattern() - Creates a formatter using a custom pattern - DateTimeFormatter.ofPattern("dd-MM-yyyy")
        DateTimeFormatter f1 = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Custom Date: " + date.format(f1));

        // format() - Formats date into String - date.format(formatter)
        System.out.println("Formatted Date: " + date.format(f1));

        // parse() - Converts formatted String into LocalDate - LocalDate.parse("09-12-2026", formatter)
        LocalDate parsedDate = LocalDate.parse("09-12-2026", f1);
        System.out.println("Parsed Date: " + parsedDate);

        // ofPattern() - Creates formatter for time - DateTimeFormatter.ofPattern("hh:mm:ss a")
        DateTimeFormatter f2 = DateTimeFormatter.ofPattern("hh:mm:ss a");
        System.out.println("Formatted Time: " + time.format(f2));

        // ofPattern() - Creates formatter for date and time - DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a")
        DateTimeFormatter f3 = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm:ss a");
        System.out.println("Formatted DateTime: " + dateTime.format(f3));

        // ISO_DATE - Formats date using ISO date format - DateTimeFormatter.ISO_DATE
        System.out.println("ISO Date: " + date.format(DateTimeFormatter.ISO_DATE));

        // ISO_TIME - Formats time using ISO time format - DateTimeFormatter.ISO_TIME
        System.out.println("ISO Time: " + time.format(DateTimeFormatter.ISO_TIME));

        // ISO_LOCAL_DATE - Formats local date - DateTimeFormatter.ISO_LOCAL_DATE
        System.out.println("ISO Local Date: " + date.format(DateTimeFormatter.ISO_LOCAL_DATE));

        // ISO_LOCAL_TIME - Formats local time - DateTimeFormatter.ISO_LOCAL_TIME
        System.out.println("ISO Local Time: " + time.format(DateTimeFormatter.ISO_LOCAL_TIME));

        // ISO_LOCAL_DATE_TIME - Formats local date and time - DateTimeFormatter.ISO_LOCAL_DATE_TIME
        System.out.println("ISO Local DateTime: " + dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        // ofLocalizedDate() - Creates formatter using localized date style - DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)
        DateTimeFormatter f4 = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL);
        System.out.println("Full Date: " + date.format(f4));

        // ofLocalizedTime() - Creates formatter using localized time style - DateTimeFormatter.ofLocalizedTime(FormatStyle.MEDIUM)
        DateTimeFormatter f5 = DateTimeFormatter.ofLocalizedTime(FormatStyle.MEDIUM);
        System.out.println("Medium Time: " + time.format(f5));

        // ofLocalizedDateTime() - Creates formatter using localized date and time style - DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM)
        DateTimeFormatter f6 = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
        System.out.println("Localized DateTime: " + dateTime.format(f6));

        // withLocale() - Changes formatter locale - formatter.withLocale(Locale.US)
        DateTimeFormatter f7 = DateTimeFormatter.ofPattern("dd MMMM yyyy")
                .withLocale(Locale.US);
        System.out.println("US Locale: " + date.format(f7));

        // getLocale() - Returns formatter locale - formatter.getLocale()
        System.out.println("Locale: " + f7.getLocale());

        // getResolverStyle() - Returns date parsing resolver style - formatter.getResolverStyle()
        System.out.println("Resolver Style: " + f1.getResolverStyle());

        // withResolverStyle() - Changes resolver style - formatter.withResolverStyle(ResolverStyle.STRICT)
        DateTimeFormatter f8 = f1.withResolverStyle(
                java.time.format.ResolverStyle.STRICT);
        System.out.println("Updated Resolver Style: " + f8.getResolverStyle());

        // toFormat() - Converts DateTimeFormatter into java.text.Format - formatter.toFormat()
        java.text.Format oldFormat = f1.toFormat();
        System.out.println("Converted Format: " + oldFormat.format(date));
    }
}
//Pattern	Meaning	Example
//dd	Day	09
//d	Day without leading zero	9
//MM	Month number	12
//MMM	Short month name	Dec
//MMMM	Full month name	December
//yy	Two-digit year	26
//yyyy	Year	2026
//HH	24-hour format	14
//hh	12-hour format	02
//mm	Minutes	30
//ss	Seconds	45
//a	AM/PM	AM
//EEEE	Full weekday	Wednesday
//EEE	Short weekday	Wed
