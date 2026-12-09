public class Weekday {
    //Array with all days of the week
    String[] daysOfWeek = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
 

    public String getDayOfWeek(int dayNumber) {
        //Checks if dayNumber is out of the index bounds of the string
        if (dayNumber<1 || dayNumber>7){
            throw new RuntimeException("Out of bounds!");
        }
        //returns the indexed value
        return daysOfWeek[dayNumber-1];
    }
}
       
