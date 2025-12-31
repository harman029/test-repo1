
public class ABC {
	String car;
	String model;
	
	void s() {
		System.out.println("hello");
	}

	public static void main(String[] args) {
		ABC a=new ABC();
		a.car="BMW";
		a.model="B03938";
		a.s();
		System.out.println(a.car);
		System.out.println(a.model);
	}

}
