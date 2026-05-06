package basics.enums;

public class UseOfEnum {
    public static void main(String[] args) {
        WeekDays today = WeekDays.Monday;
        System.out.println("Today is "+ today);
        System.out.println("Is today a weekend? " + today.isWeekend());
    }
}
