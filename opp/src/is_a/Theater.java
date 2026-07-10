package is_a;

public class Theater {
	public static void main(String[] args) {

		Movie obj = new Master();
		Master obj2 = (Master)obj;
		System.out.println(obj2.n1);
		System.out.println(obj2.n2);
	}
}