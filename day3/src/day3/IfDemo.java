package day3;

import java.util.Scanner;
public class IfDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your age");
		int age= sc.nextInt();
		
		if(age>18) {
			System.out.println("Can Vote"); 
		}else {
			System.out.println("Can't Vote"); 
		}

	}

}
