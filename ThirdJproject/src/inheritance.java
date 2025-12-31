
class Parent{
	void A() {
		System.out.println("Parent");
	}
}

class Child1 extends Parent{
	void B() {
		System.out.println("Child 1");
	}
}

class Child2 extends Parent{
	void C() {
		System.out.println("Child 2");
	}
}

public class inheritance {

	public static void main(String[] args) {
		Parent p=new Parent();
		p.A();
		Child1 c1=new Child1();
		c1.B();
		c1.A();
		Child2 c2=new Child2();
		c2.C();
		c2.A();

	}

}
