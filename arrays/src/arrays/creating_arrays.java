package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class creating_arrays {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter size");
		int size = sc.nextInt();
		int[] arr = new int[size];
		for (int i = 0; i < size; i++) {
			System.out.println("enter values "+ i+ "index");
			arr[i] = sc.nextInt();
		}
		String a = Arrays.toString(arr);
		System.out.println(a);
	}

}
