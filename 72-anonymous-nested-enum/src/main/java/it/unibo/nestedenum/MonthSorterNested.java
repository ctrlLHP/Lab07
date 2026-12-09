package it.unibo.nestedenum;

import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;

/**
 * Implementation of {@link MonthSorter}.
 */
public final class MonthSorterNested implements MonthSorter {
    /**
     * InnerMonthSorterNested
     */
    public enum Month {
        JANUARY(31),
        FEBRUARY(28),
        MARCH(31),
        APRIL(30),
        MAY(31),
        JUNE(30),
        JULY(31),
        AUGUST(31),
        SEPTEMBER(30),
        OCTOBER(31),
        NOVEMBER(30),
        DECEMBER(31);

        private final int days;

        Month(final int days) {
            this.days = days;
        }
        public static  Month fromString(String selectedMonth){
            if(selectedMonth == null || selectedMonth.isBlank()){
                throw new IllegalArgumentException("Argument can't be null or BLANK ");
            }
            String normalizedSelectedMonth = selectedMonth.toUpperCase(Locale.ROOT);
            Month match = null;
            for(Month month : values()){
                if(month.name().equals(normalizedSelectedMonth)){
                    return month; 
                }
                if(month.name().startsWith(normalizedSelectedMonth)){
                    if(match != null){
                        throw new IllegalArgumentException("Ambiguous month prefix");
                    }else{
                        match = month;
                    }
                }
            }
            if(match == null){
                throw new  IllegalArgumentException("Argument don't match with any month."); 
            }
            return match;
        }
        public int getDays() {
            return this.days;
        }
    }

    /**
     * Provides a comparator that sorts months by number of days.
     *
     * @return a comparator that sorts the Strings based on the number of days.
     */
    @Override
    public Comparator<String> sortByDays() {
        return new Comparator<String>() {
            @Override
            public int compare(String arg0, String arg1) {
                Month monthFromArg0 = Month.fromString(arg0);
                Month monthFromArg1 = Month.fromString(arg1);
                return Integer.compare(monthFromArg0.getDays(),monthFromArg1.getDays());
            }
        };
    }
    /**
     * Provides a comparator that sorts months by their order in time.
     *
     * @return a comparator that sorts the Strings based on their order in time.
     */
    @Override
    public Comparator<String> sortByOrder() {
        return new Comparator<String>() {

            @Override
            public int compare(String arg0, String arg1) {
                Month monthFromArg0 = Month.fromString(arg0);
                Month monthFromArg1 = Month.fromString(arg1);
                return Integer.compare(monthFromArg0.ordinal(),monthFromArg1.ordinal());
            }
        };
    }
}
