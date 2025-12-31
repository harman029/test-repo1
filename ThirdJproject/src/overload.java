//polymorphism
class A{
	void AB() {
		
	}
	void AB(int ABC) {
		System.out.println("this is "+ABC+ " test2");
		
	}
	void AB(int ABC, String DEF) {
		System.out.println("this is test3 "+ABC+DEF);
		
	}
}
public class overload {
	public static void main(String[] args) {
		A a=new A();
		a.AB();
		a.AB(5);
		a.AB(7, "hello");
		
	}
}

























//class calculator{
//	int add(){
//		return 0;
//	}
//	
//	int add(int a,int b) {
//		return a+b;
//	}
//	
//	int add(int a, int b, int c){
//		return a+b+c;
//	}
//}
//
//public class overload {
//	
//	public static void main(String[] args) {
//		calculator c=new calculator();
//		System.out.println(c.add());
//		System.out.println(c.add(3, 4));
//		System.out.println(c.add(10, 20, 30));
//
//	}
//
//}
