package programs____decision_statments;
import java .util.Scanner;
public class Librery {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean bookTaken = sc.nextBoolean();
		System.out.println("Enter the Delay");
	    int delay = sc.nextInt();
	    
	    double Fine = 0.0;
	    double Fineprice = 0.0;
		if(bookTaken == true) {
			if(delay <= 5) {
				Fineprice  = 0.5;
				Fine = delay*Fineprice;
				Fineprice += Fineprice;
			}else if(delay >= 5 && delay <= 10) {
				Fineprice = 1;
				Fine = delay*Fineprice;
				Fineprice += Fineprice;
			}else {
				Fineprice = 5;
				Fine = delay*Fineprice;
				Fineprice += Fineprice;
				System.out.println(Fineprice);
			}
		
			
			
		}
		
	}

}
