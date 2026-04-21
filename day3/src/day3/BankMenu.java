package day3;

import java.util.Scanner;

public class BankMenu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Menu Application ,we use switch
		Scanner sc = new Scanner(System.in);
		double balance= 1000;
		
		System.out.println("1. Check balance");
		System.out.println("2. Deposit balance");
		System.out.println("3. Withdraw");
		System.out.println("4. Exit");
		System.out.println("Enter Your Choice");
		int choice= sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("balance :"+balance);
			break;
		case 2:
			System.out.println("Enter Amount to deposit");
			double deposit = sc.nextDouble();
			balance= balance+deposit;
			System.out.println("Updated Balance:"+balance);
			break;
		case 3:
			System.out.println("Enter Amount to withdraw");
			double withdraw = sc.nextDouble();
			if(withdraw <=balance) {
				balance= balance+withdraw;
				
			}else {
				System.out.println("Insufficient balance");
			}
			break;
		case 4:
			System.out.println("Thankyou");
			System.exit(0);
			break;
		default:
			System.out.println("Choose 1 to 4 between");
				
		}
	}

}
