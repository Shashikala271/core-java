class CalendarRunner{
public static void main(String[] calendarinfo){

Calendar calendar =new Calendar();
calendar.calendarId=1;
calendar.calendarBrand="Microsoft";

Day day=new Day();
calendar.day=day;
day.dayId=2;
day.dayName="Monday";

calendar.getCalendarDetails();

}


}