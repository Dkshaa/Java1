package day3;

import java.util.Scanner;

public class NestedIfDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//if inside one more if
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter age");

		int age = sc.nextInt();
		if(age>18) {
			System.out.println("Eneer weight");
			int weight= sc.nextInt();
				if(weight >40) {
					System.out.println("Can give blood");
				}else {
					System.out.println("Cant give blood");
				}
		
		}

}
}