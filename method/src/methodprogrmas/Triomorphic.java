package methodprogrmas;

public class Triomorphic {
	public static int count(int number) {
		int count = 0;
		while (number != 0) {
			number = number / 10;
			count++;
		}

		return count;
	}
	public static int trio(int number) {
		int trio = number *number*number;
		return trio;
	}
	public static int power(int number) {
		int pow = 1;
		for (int i =1 ;i<= number;i++) {
			pow = pow * 10;
		}
		return pow;
		
	}
	/*public static int power( int number) {
		int a = count(number);
		int pow =1;
		for (int i =1 ;i <= a;i++) {
			pow  = pow * 10;
		}
		return pow;
	}*/
	public static boolean automorphic(int number) {
		int v1 = count(number);
		int v2 = power(v1);
		int v3 = trio(number);
		return v3 % v2 == number;
	}
	public static void main(String[] args) {
		boolean auto = automorphic(25);
		boolean auto2 = automorphic(376);
		boolean auto3 = automorphic(5);
		boolean auto4 = automorphic(235);
		boolean auto5 = automorphic(325);
		System.out.println(auto);
		System.out.println(auto2);
		System.out.println(auto3);
		System.out.println(auto4);
		System.out.println(auto5);
	}

}
