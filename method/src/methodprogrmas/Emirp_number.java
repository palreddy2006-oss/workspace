package methodprogrmas;

public class Emirp_number {
	public static boolean prime(int a) {
		int countPrime = 0;
		for(int i = 2;i <= a/2;i++) {
			if(a % i == 0) {
				countPrime++;
				break;
			}
			
		}
		System.out.println(countPrime);
		return countPrime==0;
	}
	public static int reverse(int a) {
		int reverse1 = 0;
		while( a != 0) {
			 int lastDigit=a%10;
			reverse1 = (reverse1*10) + lastDigit;
			a=a/10;
		}
		System.out.println(reverse1);
		return reverse1;
		
	}
	public static boolean prime2(int a) {

		int countPrime = 0;
		for(int i = 2;i <= a/2;i++) {
			if(i % a == 0) {
				countPrime++;
				break;
			}
			
		}
		System.out.println("-->"+countPrime);
		return countPrime==0;
	
	}public static boolean emirp(int a) {
		boolean v1 = prime(a);
		int v2 = reverse(a);
		boolean v3 = prime2(a);
		return v1 == v3;
	}
	public static void main(String[] args) {
		boolean v4 = emirp(12);
		System.out.println(v4);
		
	}

}
