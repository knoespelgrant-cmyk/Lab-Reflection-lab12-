public class Main {
    public static void main(String[] args) {
        Weekday weekday = new Weekday();
        System.out.println(weekday.getDayOfWeek(1));
        System.out.println(weekday.getDayOfWeek(7));
        //Will throw the out of bounds error
        System.out.println(weekday.getDayOfWeek(8));
    }
}
