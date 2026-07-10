package Throw;

import java.util.Scanner;

public class voting_checked_Exception_ {

	public static void main(String[] args) throws VotingNotPossible_2{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		int age = sc.nextInt();
		if(age < 18) {
			throw new VotingNotPossible_2(" you are under age");
		}else{
			System.out.println("eligible");
		}
		
	}


}
