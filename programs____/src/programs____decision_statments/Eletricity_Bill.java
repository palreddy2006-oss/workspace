package programs____decision_statments;
import java.util.Scanner;

public class Eletricity_Bill {
	public static void main(String[] args) {
		double bill=0;
		double bill1 = 0;
		double bill2 =0;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter how units you consumed");
		int consumed = sc.nextInt() ;
		
			if(consumed < 100) {
				if(consumed <= 50) {
					System.out.println("per uint price is 1.95 rupees");
					double unit = 1.95;
					bill = consumed*unit;
					System.out.println(bill);
				}else {
					System.out.println("per unit price is 3.10 rupees");
					double unit = 3.10;
					bill = consumed*unit;
					System.out.println(bill);
				}}
				else if(consumed >= 100 && consumed <= 201) {
					if(consumed <= 100 && consumed >=0) {
						System.out.println("per uint price is 3.40 rupees");
						double unit = 3.40;
						bill1 = consumed*unit;
						System.out.println(bill1);
					}else {
						System.out.println("per unit price is 4.80 rupees");
						double unit = 4.80;
						bill2 = consumed*unit;
						bill2 += bill1;
						System.out.println(bill2);
					}
					}
			
	

}}
