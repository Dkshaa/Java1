package Constructors;

public class ThisDemo {
	//non-static
	int i= 100;
	int j=900;
	static int k=90;
	
	void disp(int i)
	{
		System.out.println("before this");
		System.out.println(i+"\t"+j+"\t"); //10 900 90
		System.out.println("after this");
		System.out.println(this.i+"\t"+j+"\t"); //100 900
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThisDemo t = new ThisDemo();
		t.disp(10); //

	}

}
