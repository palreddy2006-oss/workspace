package programs____decision_statments;
import java.util.Scanner;
public class Tax {
	public static void main(String[] args) {
	Scanner sc =  new Scanner(System.in);
	System.out.println("Enter salary");
	int salaryRecived;
	int salary = sc.nextInt();
	if(salary <= 400000) {
		System.out.println("Tax will be nill");
	}else if(salary >= 400000 && salary <= 800000){
		System.out.println("Tax will be 5%");
		 int Tax=5;
		salaryRecived = (salary / 100)* Tax;
		System.out.println(salaryRecived);
	}else if (salary >= 800000 && salary <= 1200000) {
		System.out.println("Tax will be 10%");
		int Tax=10;
		salaryRecived = (salary / 100)* Tax;
		System.out.println(salaryRecived);
	}else if (salary >= 1200000 && salary <= 1600000) {
		System.out.println("Tax will be 15%");
		int Tax=15;
		salaryRecived = (salary / 100)* Tax;
		System.out.println(salaryRecived);
	}else if (salary >= 160000 && salary <= 2000000) {
		System.out.println("Tax will be 20%");
		int Tax=20;
		salaryRecived = (salary / 100)* Tax;
		System.out.println(salaryRecived);
	}else if (salary >= 2000000 && salary <= 2400000) {
		System.out.println("Tax will be 25%");
		int Tax=25;
		salaryRecived = (salary / 100)* Tax;
		System.out.println(salaryRecived);
	}else if (salary >= 2400000 && salary <= 3000000) {
		System.out.println("Tax will be 30%");
		int Tax=30;
		salaryRecived = (salary / 100)* Tax;
		System.out.println(salaryRecived);
	}else {
		System.out.println("Tax will be 40%");
		int Tax=40;
		salaryRecived = (salary / 100)* Tax;
		System.out.println(salaryRecived);
	}
	
	}

}
