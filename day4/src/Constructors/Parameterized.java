package Constructors;


public class Parameterized {
	int i;
	//default constructor-->will be stored at object creation time
	public Parameterized() {
		System.out.println("Default constructor");
	}
	public Parameterized(int i) {
		this.i = i;
	}

	public static void main(String[] args) {
		
		
			// TODO Auto-generated method stub
			Parameterized pt = new Parameterized();
			Parameterized pt1 = new Parameterized(100);
			
			System.out.println(pt.i);
			
			System.out.println(pt1.i);
			
		

	}
}
