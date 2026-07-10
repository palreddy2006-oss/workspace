package Throw;

import java.util.Scanner;

public class voting{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		int age = sc.nextInt();
		if(age < 18) {
			throw new VotingNotPossible(" you are under age");
		}else{
			System.out.println("eligible");
		}
		
	}

}
