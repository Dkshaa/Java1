package day3;

public class LogicalAnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a= 10;
		int b= 20;
		//logical and
		System.out.println(a<b && ++a >b); //false
		
		System.out.println(a);
		
		//bitwise and cchecks 2nd condition even if 1st condtition is false
		System.out.println(a>b && ++a >b);
		System.out.println(a);

	}

}
