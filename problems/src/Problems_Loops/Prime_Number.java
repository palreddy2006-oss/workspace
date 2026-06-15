package Problems_Loops;
import java.util.Scanner;
public class Prime_Number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any numbers");
		int number = sc.nextInt();
		if(number > 1) {
			for(int i = number ; i <= 100 ; i++) {
				if((i % 1 == 0 && i % i ==0) && (i % 2 != 0)) {
					System.out.println(i);
				}
			}
		}else {
			System.out.println("enter valid number");
		}
	}

}
