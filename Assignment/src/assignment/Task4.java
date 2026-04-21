package assignment;
import java.util.Scanner;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("Give your input");
		
		char ch = sc.next().charAt(0);
		
		if(ch>='a' && ch<='z') {
			System.out.println("Given input isa alphabet");
		}else
		{
			System.out.println("Given input is not alphabet");
		}
		//Check whether a given i/p is alphabet or not
		
	}

}
