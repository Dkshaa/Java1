package day4;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num =sc.nextInt();
		int a=0,b=1;
		for(int i =2;i<=num;i++) {
			int next =a+b;
			System.out.println(next);
			a=b;
			b=next;
			
		}

	}

}
