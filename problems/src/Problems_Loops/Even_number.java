package Problems_Loops;
import java.util.Scanner;
public class Even_number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number");
		int n = 0;
		int number = sc.nextInt();
	if(number % 2 == 0) {
		for(number = number ; number <= 100 ;number++) {
			n = number % 2;
			if(n == 0) {
				System.out.println(number);
			}
		}
	}else {
		System.out.println("odd number");
	}
	sc.close();
	}

}
