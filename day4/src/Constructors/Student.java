package Constructors;

public class Student {
	int sno;
	String name;
	String address;
	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student st=new Student();
		st.setSno(100);
		st.setName("raja");
		st.setAddress("nepal");
		System.out.println(st.getSno()+"\t"+st.getName()+"\t"+st.getAddress());

	}

	
}
