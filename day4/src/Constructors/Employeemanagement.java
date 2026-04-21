package Constructors;

public class Employeemanagement {
	int empId;
	String empName;
	double salary;
	
	/**
	 * @return the empId
	 */
	public int getEmpId() {
		return empId;
	}

	/**
	 * @param empId the empId to set
	 */
	public void setEmpId(int empId) {
		this.empId = empId;
	}

	/**
	 * @return the empName
	 */
	public String getEmpName() {
		return empName;
	}

	/**
	 * @param empName the empName to set
	 */
	public void setEmpName(String empName) {
		this.empName = empName;
	}

	/**
	 * @return the salary
	 */
	public double getSalary() {
		return salary;
	}

	/**
	 * @param salary the salary to set
	 */
	public void setSalary(double salary) {
		this.salary = salary ;
	}
	//Method to increase salary by 10%
	public void increaseSalary() {
		 salary = salary + (salary * 10 / 100);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employeemanagement em = new Employeemanagement();
		em.setEmpId(0);
		em.setEmpName("shiva");
		em.setSalary(100);
		System.out.println(em.getEmpId()+" "+ em.getEmpName()+" "+em.getSalary());
		//Before increment
		System.out.println("Before increase"+" "+em.getSalary());
		//After increment
		em.increaseSalary();
		System.out.println("After increase"+" "+em.getSalary());
		
		

	}

}
