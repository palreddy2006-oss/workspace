package programs____decision_statments;
import java.util.Scanner;
public class Valid_Triangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter angles");
		int angle1 = sc.nextInt();
		int angle2 = sc.nextInt();
		int angle3 = sc.nextInt();
		int angle4 = angle1 + angle2 + angle3;
		if(angle4 == 180) {
		if(angle1 == angle3) {
			if(angle2 == 90 && angle1 != angle2) {
				System.out.println("Right angle iososceles trinangle");
			}else if(angle1 != angle2) {
			System.out.println("Isosceles Tringle");
			}
		}
		if(angle2 == 90 || angle1 == 90 || angle3 == 90) {
			
			System.out.println("Right angle");
		}
		if(angle1 == angle2 && angle2 == angle3 && angle1 == angle3) {
			System.out.println("Equilateral triangle");
		}
		
	}else {
		System.out.println("triangle is invalid");
	}

}}
/*else if (angle1 == angle2 && angle2 == angle3) {
System.out.println("Equilateral triangle");
}*/