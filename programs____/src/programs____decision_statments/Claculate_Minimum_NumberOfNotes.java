package programs____decision_statments;
import java.util.Scanner;
public class Claculate_Minimum_NumberOfNotes { 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int amount = sc.nextInt();
	//int amount = 1981;
	int count = 0;
	int notes=0;
	int remaining=0;
	if(amount >= 500) {
		notes = amount/500 ;
		 amount = amount%500 ;
		count += notes;
		//remaining = amount;reverse cheste appudu work avutundhi
		System.out.println("500-->"+notes);
	}
	if(amount >= 200) {
		notes = amount/200 ;
		 amount = amount%200 ;
		count += notes;
		//remaining = amount;
		System.out.println("200-->"+notes);
	}
	if(amount >= 100) {
		notes = amount/100 ;
		 amount = amount%100 ;
		count += notes;
		//remaining = amount;
		System.out.println("100-->"+notes);
	}
	if(amount >= 50) {
		notes = amount/50 ;
		 amount = amount%50 ;
		count += notes;
		//remaining = amount;
		System.out.println("50-->"+notes);
	}
	if(amount >= 20) {
		notes = amount/20 ;
		 amount = amount%20 ;
		count += notes;
		//remaining = amount;
		System.out.println("20-->"+notes);
	}
	if(amount >=10) {
		notes = amount/10 ;
		 amount = amount%10 ;
		count += notes;
		//remaining = amount;
		System.out.println("10-->"+notes);
	}
	if(amount >= 5) {
		notes = amount/5 ;
		 amount = amount%5 ;
		count += notes;
		//remaining = amount;
		System.out.println("5-->"+notes);
	}
	if(amount >= 2) {
		notes = amount/2 ;
		 amount = amount%2 ;
		count += notes;
		//remaining = amount;
		System.out.println("2-->"+notes);
	}
	if(amount >= 1) {
		notes = amount/1 ;
		 amount = amount%1 ;
		count += notes;
		//remaining = amount;
		System.out.println("1-->"+notes);
	}
	System.out.println(count);
	
}}
