package day4;

public class EvenNumbers {
	//Factorial of a number
	static void factorial(int n) 
	{
		int fact =1;
		for(int i=1;i<=n;++i) {
			fact= fact*i;
		}
		System.out.println("factorial"+fact);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Even numbers
		for(int i=1;i<=4;i++) {
			if(i%2==0)
			System.out.println("Even"+i);
			factorial(i);
		}
		
	}

}
