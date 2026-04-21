package day4;

import java.util.Scanner;

public class Calculate {
	int add(int a ,int b)
	{
		return a+b;
	}
	int sub(int a ,int b)
	{
		return a-b;
	}
	int mul(int a ,int b)
	{
		return a*b;
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Calculate c = new Calculate();
		int a =0;
		int b=0;
		int res=0;
		while (true)
		{
			System.out.println("=============================================");
			System.out.println("             1)add                           ");
			System.out.println("             2)sub                           ");
			System.out.println("             3)mul                           ");
			System.out.println("             4)exit                           ");
			System.out.println("=============================================");
			
			System.out.println("Enter the choice");
			int choice= sc.nextInt();
			switch(choice){
			case 1:
				System.out.println("Enter the first number");
				a=sc.nextInt();
				System.out.println("Enter the second number");
				b=sc.nextInt();
				res= c.add(a, b);
				System.out.println("Addtion of Two Numbers : " + res);
				break;
				
			case 2:
				System.out.println("Enter the first number");
				a=sc.nextInt();
				System.out.println("Enter the second number");
				b=sc.nextInt();
				res= c.sub(a, b);
				System.out.println("Subtraction of Two Numbers : " + res);
				break;
				
			case 3:
				System.out.println("Enter the first number");
				a=sc.nextInt();
				System.out.println("Enter the second number");
				b=sc.nextInt();
				res= c.mul(a, b);
				System.out.println("Multiplication of Two Numbers : " + res);
				break;
				
			case 4:
				System.out.println("Thx for using this application");
				System.exit(0);
			default:
				System.out.println("Choose 1 to 4 between");
			}
	
		}
	}

}
