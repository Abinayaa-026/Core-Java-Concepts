
package DateAndTimeMethods;

import java.util.Date;

public class DateMethods {

    public static void main(String[] args) {

        // Date() - Creates current date and time - new Date()
        Date d1 = new Date();

        System.out.println("Current Date: " + d1);

        // getTime() - Returns milliseconds since January 1, 1970 - date.getTime()
        long ms = d1.getTime();

        System.out.println("Milliseconds: " + ms);

        // setTime() - Sets date and time using milliseconds - date.setTime(ms)
        Date d2 = new Date();
        d2.setTime(ms + 86400000);

        System.out.println("After Setting Time: " + d2);

        // before() - Checks whether one date is before another date - date.before(d2)
        System.out.println("Before: " + d1.before(d2));

        // after() - Checks whether one date is after another date - date.after(d2)
        System.out.println("After: " + d1.after(d2));

        // equals() - Checks whether two dates are equal - date.equals(d2)
        System.out.println("Equals: " + d1.equals(d2));

        // compareTo() - Compares two dates and returns -1, 0, or 1 - date.compareTo(d2)
        System.out.println("CompareTo: " + d1.compareTo(d2));

        // toString() - Converts date into String - date.toString()
        System.out.println("To String: " + d1.toString());

        // clone() - Creates a copy of the date object - (Date) date.clone()
        Date d3 = (Date) d1.clone();

        System.out.println("Cloned Date: " + d3);

    }

}
