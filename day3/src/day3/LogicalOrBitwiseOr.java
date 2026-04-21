package day3;

public class LogicalOrBitwiseOr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a= 10;
		int b= 20;
		//logical Or doesnot checks 2nd condition  if 1st condtition is true
		System.out.println(a<b || ++a >b); //false
		
		System.out.println(a);//10
		
		//bitwise Or checks 2nd condition even if 1st condtition is true
		System.out.println(a<b | ++a >b);
		System.out.println(a);//11

	}

}
