// STUDENT NAME: Katelyn Ho
// DATE: 6/16/2026

public class Main 
{
  public static void main(String[] args) 
	{

		/***** DECLARATION SECTION *****/
        int year = 2020;
        int month = 2;
        int day = 2;
        int yearBirth = 1918;
        int monthBirth = 8;
        int dayBirth = 26;
        int a =(14 - month) / 12;
        int y = year + 4800 - a;
        int m = month + 12*a - 3;
        int a2 =(14 - monthBirth) / 12;
        int y2 = yearBirth + 4800 - a2;
        int m2 = monthBirth + (12 * a2) - 3;



		/***** INITIALIZATION SECTION *****/


		/***** INPUT SECTION *****/
		// N/A (no input for this lab)
		
		/***** CALCULATION & PROCESSING SECTION *****/
        int julianDayToday = day + ((153*m)+2)/5 + 365*y + ( y / 4) - (y / 100) + (y / 400) - 32045;
        int julianDayBirthday = dayBirth + ((153*m2)+2)/5 + 365*y2 + ( y2 / 4) - (y2 / 100) + (y2 / 400) - 32045;
        int julianDayDifference = julianDayToday - julianDayBirthday;
        int approxAge = julianDayDifference / 365;
        System.out.println(approxAge);
		
		/***** OUTPUT SECTION *****/
         System.out.println("Julian Day Number for today's date," + " " + month + "/" + day + "/" + year + ", is" + " " + julianDayToday);
         System.out.println();
        System.out.println("Julian Day Number for birthday," + " " + monthBirth + "/" + dayBirth + "/" + yearBirth + ", is" + " " + julianDayBirthday);
          System.out.println();
        System.out.println("The difference in days is" + " " + julianDayDifference + ", which makes you approximately" + " " + approxAge + " " + "years old!");

  }
}