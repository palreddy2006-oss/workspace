package polymorphisms;

public class B extends A {
	static int a = 30;
	int b = 40;

	public static void demo1() {
		System.out.println("satic method b");
	}

	public void demo2() {
		System.out.println("non satic method B");
	}

	public static void main(String[] args) {
		A a = new B();
		System.out.println(a.a);
		System.out.println(a.b);
		a.demo1();
		a.demo2();
		
	}
}
