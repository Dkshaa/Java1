package FlowControl;
import java.util.Scanner;

public class FahrenheitToCelsius {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Temperature in Fahrenheit");
		
		double fahrenheit = sc.nextDouble();
		double celsius;
		
		if(fahrenheit >=32) {
			celsius = ((5*fahrenheit)-32)/9;
			System.out.println("Temperature in Celsius: " + celsius);

	}else {
		celsius = ((5*fahrenheit)-32)/9;
		System.out.println("Temperature in freezing: " + celsius);
	}

}
}
