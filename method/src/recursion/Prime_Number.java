package recursion;

public class Prime_Number {
	public static boolean isprime(int n,int f) {
		if(f == 1) {
			return true;
		}
		if(n % f == 0) {
			return false;
		}
		return isprime(n,f-1);
	}
	public static void main(String[] args) {
			System.out.println(isprime(12,7));
	}

}
