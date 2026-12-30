package DateAndTimeMethods;

import java.time.LocalDate;
import java.time.Period;

public class PeriodMethods {

    public static void main(String[] args) {

        LocalDate startDate = LocalDate.of(2020, 1, 10);
        LocalDate endDate = LocalDate.of(2026, 12, 9);

        // between() - Calculates difference between two dates - Period.between(startDate, endDate)
        Period p1 = Period.between(startDate, endDate);
        System.out.println("Period: " + p1);

        // getYears() - Returns difference in years - period.getYears()
        System.out.println("Years: " + p1.getYears());

        // getMonths() - Returns remaining months - period.getMonths()
        System.out.println("Months: " + p1.getMonths());

        // getDays() - Returns remaining days - period.getDays()
        System.out.println("Days: " + p1.getDays());

        // of() - Creates Period using years, months and days - Period.of(2, 5, 10)
        Period p2 = Period.of(2, 5, 10);
        System.out.println("Created Period: " + p2);

        // ofYears() - Creates Period using years - Period.ofYears(5)
        System.out.println("Years Period: " + Period.ofYears(5));

        // ofMonths() - Creates Period using months - Period.ofMonths(6)
        System.out.println("Months Period: " + Period.ofMonths(6));

        // ofWeeks() - Creates Period using weeks - Period.ofWeeks(3)
        System.out.println("Weeks Period: " + Period.ofWeeks(3));

        // ofDays() - Creates Period using days - Period.ofDays(15)
        System.out.println("Days Period: " + Period.ofDays(15));

        // plus() - Adds another Period - period.plus(Period.ofDays(5))
        System.out.println("Plus Period: " + p2.plus(Period.ofDays(5)));

        // minus() - Subtracts another Period - period.minus(Period.ofDays(5))
        System.out.println("Minus Period: " + p2.minus(Period.ofDays(5)));

        // multipliedBy() - Multiplies Period values - period.multipliedBy(2)
        System.out.println("Multiplied Period: " + p2.multipliedBy(2));

        // negated() - Reverses Period values - period.negated()
        System.out.println("Negated Period: " + p2.negated());

        // normalized() - Converts excess months into years - period.normalized()
        Period p3 = Period.of(2, 15, 10);
        System.out.println("Normalized Period: " + p3.normalized());

        // isZero() - Checks whether Period is zero - period.isZero()
        System.out.println("Is Zero: " + p2.isZero());

        // isNegative() - Checks whether Period has negative values - period.isNegative()
        System.out.println("Is Negative: " + p2.isNegative());

        // toTotalMonths() - Returns total months from years and months - period.toTotalMonths()
        System.out.println("Total Months: " + p2.toTotalMonths());

        // addTo() - Adds Period to a date - period.addTo(date)
        System.out.println("Add To Date: " + p2.addTo(startDate));

        // subtractFrom() - Subtracts Period from a date - period.subtractFrom(date)
        System.out.println("Subtract From Date: " + p2.subtractFrom(endDate));
    }
}
