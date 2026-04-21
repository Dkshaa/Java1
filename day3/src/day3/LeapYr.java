package day3;

import java.util.Scanner;

public class LeapYr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//leap yr comes every 4 yr
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter year");
		
		int year= sc.nextInt();
			if((year%4 ==0 && year%100 !=0) || (year%400 ==0)) {
				System.out.println("Given year is leap year");
			}else {
				System.out.println("Given year is not leap year");
		}

	}

}
