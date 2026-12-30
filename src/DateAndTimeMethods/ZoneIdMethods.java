
package DateAndTimeMethods;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.Instant;
import java.util.Set;

public class ZoneIdMethods {

    public static void main(String[] args) {

        // systemDefault() - Returns system default time zone - ZoneId.systemDefault()
        ZoneId z1 = ZoneId.systemDefault();
        System.out.println("System Time Zone: " + z1);

        // of() - Creates ZoneId using time zone name - ZoneId.of("Asia/Kolkata")
        ZoneId z2 = ZoneId.of("Asia/Kolkata");
        System.out.println("Kolkata Time Zone: " + z2);

        // getId() - Returns time zone ID - zone.getId()
        System.out.println("Zone ID: " + z2.getId());

        // getDisplayName() - Returns display name of time zone - zone.getDisplayName(style, locale)
        System.out.println("Display Name: " +
                z2.getDisplayName(java.time.format.TextStyle.FULL,
                        java.util.Locale.ENGLISH));

        // getAvailableZoneIds() - Returns all available time zone IDs - ZoneId.getAvailableZoneIds()
        Set<String> zones = ZoneId.getAvailableZoneIds();
        System.out.println("Total Available Zones: " + zones.size());

        // normalized() - Converts fixed-offset zone into ZoneOffset when possible - zone.normalized()
        ZoneId z3 = ZoneId.of("UTC+05:30");
        System.out.println("Normalized Zone: " + z3.normalized());

        // of() - Creates fixed time zone offset - ZoneOffset.of("+05:30")
        ZoneOffset offset = ZoneOffset.of("+05:30");
        System.out.println("Fixed Offset: " + offset);

        // getRules() - Returns time zone rules - zone.getRules()
        System.out.println("Zone Rules: " + z2.getRules());

        // from() - Creates ZoneId from temporal information - ZoneId.from(temporal)
        ZoneId z4 = ZoneId.from(
                java.time.ZonedDateTime.now(z2));
        System.out.println("Zone From DateTime: " + z4);

        // equals() - Checks whether two zones are equal - zone.equals(z2)
        System.out.println("Equals: " + z2.equals(ZoneId.of("Asia/Kolkata")));

        // toString() - Converts ZoneId into String - zone.toString()
        System.out.println("To String: " + z2.toString());
    }
}
