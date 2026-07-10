package is_a;

public class Driver {
	public static void main(String[] args) {
		B b = new B();
		System.out.println(b.a);
		System.out.println(b.b);
		System.out.println(b.c);
		System.out.println(b.d);
		b.test();
		b.add();
		String s = b.toString();
		System.out.println(s);
	}

}
