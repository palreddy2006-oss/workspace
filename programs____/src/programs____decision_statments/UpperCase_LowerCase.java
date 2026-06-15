package programs____decision_statments;
import java.util.Scanner;
public class UpperCase_LowerCase {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char letter = sc.next().charAt(0);
		if(letter >= 65 && letter <= 90 ) {
			System.out.println("UpperCase");
		}else {
			System.out.println("LowerCase");
		}
	}

}
