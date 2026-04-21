package day4;

import java.util.Scanner;

public class PrimeNbr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		
		int num=sc.nextInt();
		boolean isPrime= true;
		
		if(num <=1) {
			isPrime = false;
		}else {
			for(int i=2;i<num;i++) {
				if(num%i==0) {
					isPrime = false;
					break;
				}
			}
		}
		if(isPrime) {
			System.out.println("Given number is prime");
		}else {
			System.out.println("Given number is not prime");
		}
	}

}
