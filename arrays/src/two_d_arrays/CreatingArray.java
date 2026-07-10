package two_d_arrays;

import java.util.Scanner;

public class CreatingArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter no of rows");
		int rows = sc.nextInt();
		int[][] arr = new int[rows][];
		for (int i = 0; i < arr.length; i++) {
			System.out.println("enter no of columns");
			int col = sc.nextInt();
			int[] temp = new int[col];
			for (int j = 0; j < col; j++) {
				System.out.println("enter elements in " + j + 1 + " col");
				temp[j] = sc.nextInt();
			}
			arr[i] = temp;

		}
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

	}

}
