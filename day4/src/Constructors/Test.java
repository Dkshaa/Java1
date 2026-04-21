package Constructors;

public class Test {
	
	int i;
	//default constructor-->will be stored at object creation time
	public Test() {
		i=100;
		System.out.println("Default constructor");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test t =new Test();
		Test t1 = new Test();
		System.out.println(t1);
	}

}
