package DateAndTimeMethods;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class CalenderMethods {

    public static void main(String[] args) {

        // Calendar() - Creates a Calendar object - Calendar.getInstance()
        Calendar cal = new GregorianCalendar(2026, Calendar.DECEMBER, 9, 10, 30, 0);

        // get() - Returns the specified calendar field - cal.get(Calendar.YEAR)
        System.out.println("Year: " + cal.get(Calendar.YEAR));

        // get() - Returns month (January = 0) - cal.get(Calendar.MONTH)
        System.out.println("Month: " + (cal.get(Calendar.MONTH) + 1));

        // get() - Returns day of the month - cal.get(Calendar.DAY_OF_MONTH)
        System.out.println("Day: " + cal.get(Calendar.DAY_OF_MONTH));

        // get() - Returns hour in 24-hour format - cal.get(Calendar.HOUR_OF_DAY)
        System.out.println("Hour: " + cal.get(Calendar.HOUR_OF_DAY));

        // get() - Returns minute - cal.get(Calendar.MINUTE)
        System.out.println("Minute: " + cal.get(Calendar.MINUTE));

        // get() - Returns second - cal.get(Calendar.SECOND)
        System.out.println("Second: " + cal.get(Calendar.SECOND));

        // set() - Sets a calendar field - cal.set(Calendar.YEAR, 2027)
        cal.set(Calendar.YEAR, 2027);
        System.out.println("Updated Year: " + cal.get(Calendar.YEAR));

        // add() - Adds or subtracts a specified amount - cal.add(Calendar.DAY_OF_MONTH, 5)
        cal.add(Calendar.DAY_OF_MONTH, 5);
        System.out.println("After Adding 5 Days: " + cal.getTime());

        // roll() - Changes a field without changing larger fields - cal.roll(Calendar.MONTH, 1)
        cal.roll(Calendar.MONTH, 1);
        System.out.println("After Rolling Month: " + cal.getTime());

        // getTime() - Returns Calendar date as a Date object - cal.getTime()
        System.out.println("Date: " + cal.getTime());

        // getTimeInMillis() - Returns time in milliseconds - cal.getTimeInMillis()
        System.out.println("Milliseconds: " + cal.getTimeInMillis());

        // setTimeInMillis() - Sets calendar using milliseconds - cal.setTimeInMillis(ms)
        long ms = cal.getTimeInMillis();
        cal.setTimeInMillis(ms);
        System.out.println("Set Using Milliseconds: " + cal.getTime());

        // before() - Checks whether calendar is before another - cal.before(cal2)
        Calendar cal2 = new GregorianCalendar(2027, Calendar.DECEMBER, 31);
        System.out.println("Before: " + cal.before(cal2));

        // after() - Checks whether calendar is after another - cal.after(cal2)
        System.out.println("After: " + cal.after(cal2));

        // compareTo() - Compares two calendars - cal.compareTo(cal2)
        System.out.println("CompareTo: " + cal.compareTo(cal2));

        // isLeapYear() - Checks whether a year is a leap year - ((GregorianCalendar) cal).isLeapYear(year)
        GregorianCalendar gc = new GregorianCalendar();
        System.out.println("Leap Year: " + gc.isLeapYear(2028));

        // getActualMaximum() - Returns maximum valid value of a field - cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        System.out.println("Maximum Days: " + cal.getActualMaximum(Calendar.DAY_OF_MONTH));

        // getActualMinimum() - Returns minimum valid value of a field - cal.getActualMinimum(Calendar.DAY_OF_MONTH)
        System.out.println("Minimum Days: " + cal.getActualMinimum(Calendar.DAY_OF_MONTH));

        // clear() - Clears all calendar fields - cal.clear()
        Calendar cal3 = Calendar.getInstance();
        cal3.clear();
        System.out.println("Calendar Cleared: " + cal3.isSet(Calendar.YEAR));

        // isSet() - Checks whether a calendar field has a value - cal.isSet(Calendar.YEAR)
        System.out.println("Year Is Set: " + cal.isSet(Calendar.YEAR));

        // getFirstDayOfWeek() - Returns first day of the week - cal.getFirstDayOfWeek()
        System.out.println("First Day Of Week: " + cal.getFirstDayOfWeek());

        // getMinimalDaysInFirstWeek() - Returns minimum days in the first week - cal.getMinimalDaysInFirstWeek()
        System.out.println("Minimum Days In First Week: " + cal.getMinimalDaysInFirstWeek());

        // getTimeZone() - Returns the calendar time zone - cal.getTimeZone()
        System.out.println("Time Zone: " + cal.getTimeZone().getID());

        // setTimeZone() - Sets the calendar time zone - cal.setTimeZone(TimeZone.getTimeZone("UTC"))
        cal.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        System.out.println("Updated Time Zone: " + cal.getTimeZone().getID());
    }
}

//Calendar fields
//Field	Meaning
//Calendar.YEAR	Year
//Calendar.MONTH	Month (January = 0)
//Calendar.DATE	Day of month
//Calendar.DAY_OF_MONTH	Day of month
//Calendar.DAY_OF_WEEK	Day of week
//Calendar.DAY_OF_YEAR	Day of year
//Calendar.HOUR	12-hour clock
//Calendar.HOUR_OF_DAY	24-hour clock
//Calendar.MINUTE	Minute
//Calendar.SECOND	Second
//Calendar.MILLISECOND	Millisecond
//Calendar.AM_PM	AM or PM
