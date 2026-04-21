package assignment;
import java.util.Scanner;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//to check if a given input is digit or not digit
		Scanner sc = new Scanner(System.in);
		System.out.println("Give your input ");
		
		
		//for number
		if(sc.hasNextInt()) {
			System.out.println("Given input  is digit");
		}else {
			System.out.println("Given input  is not a digit");
		}
		
		//for string: next() & nextLine()-->these are always string so no need to check		
		
		
	}

}
