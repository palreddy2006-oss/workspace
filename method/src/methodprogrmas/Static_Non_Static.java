package methodprogrmas;

public class Static_Non_Static {
	public static void demo() {
		System.out.println("Static method");
		Static_Non_Static obj = new Static_Non_Static();
		obj.demo2();
	}
	public void demo2() {
		System.out.println("11 non static method");
		demo3();
	}
	public static void demo3() {
		System.out.println("12 non static method");
		Static_Non_Static Obj2 = new Static_Non_Static();
		Obj2.demo4();
	}
	public void demo4() {
		System.out.println("13 non static method");
	}
	public static void main(String[] args) {
		Static_Non_Static obj3 = new Static_Non_Static();
		obj3.demo2();
		
	}
}

