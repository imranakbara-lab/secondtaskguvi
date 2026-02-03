package quvitaskfor;

import java.util.Scanner;

public class Weekdaysarray {
	
	public static void main (String[] args) {
		

		String[] days = {"Sunday", "Monday", "Tuesday","Wednesday", "Thuresday", "Friday", "Saturday"};
		
	Scanner sc = new Scanner (System.in);	
	
	try {
		System.out.println("Enter the Index ( 0 to 6 ): ");
		int index = sc.nextInt();
		
		System.out.println("Day is : " + days[index]);
		
	}catch (ArrayIndexOutOfBoundsException e) {
		
		System.out.println("Invalid Day Index ! Enter the Value Between 0 to 6");
		
	} catch (Exception e) {
		System.out.println("Please Enter the Valid No");
	}
	sc.close();	
	
}
}
