package basics.enums;

//use public enum instead of public class
public enum WeekDays {
    Sunday,
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday;

    public boolean isWeekend() {
        return this == Sunday || this == Saturday;
    }

}

