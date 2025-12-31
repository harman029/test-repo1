//Encapsulation
public class Employee {
	
	private String name;
	private int salary;
	private int age;
	
	public Employee(String name, int salary, int age) {
		this.name=name;
		this.age=age;
		this.salary=salary;
	}
	
	public String getName() {
		return name;
	}
	
	public int getSalary(){
		return salary;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public void setAge(int age) {
		this.age=age;
	}

	public static void main(String[] args) {
		Employee emp=new Employee("Radhika",15000,21);
		emp.setName("Harman");
		System.out.println(emp.getAge());
		System.out.println(emp.getName());
		Employee emp1=new Employee("aaaa",10000,34);
		emp1.setAge(55);
		System.out.println(emp1.getName());
		System.out.println(emp1.getAge());
	}

}
