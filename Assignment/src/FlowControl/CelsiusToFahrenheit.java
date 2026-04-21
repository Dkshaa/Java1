package FlowControl;
import java.util.Scanner;

public class CelsiusToFahrenheit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter temperature in Celsius");
		double temp = sc.nextDouble();
		double fahrenheit;
		
		if(temp >=0) {
			 fahrenheit = (temp * 9 / 5) + 32;
			System.out.println("Temperature in fahrenheit is:" + fahrenheit );
		}else {
			fahrenheit = (temp * 9 / 5) + 32;
			System.out.println("Temperature in freezing outside:" + fahrenheit );
		}
		
		
	}

}
