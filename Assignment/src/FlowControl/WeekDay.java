package FlowControl;
import java.util.Scanner;

public class WeekDay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter week");
		
		int week =sc.nextInt();
		
		if(week ==1 || week==7) {
			System.out.println("Yay,its a weekend");
		}else {
			System.out.println("Oops,its a weekday");
		}

	}

}
