package two_d_arrays;

import java.util.Scanner;

public class Addition_Matrix {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("please enter rows and columns");
		int row = sc.nextInt();
		int col = sc.nextInt();
		System.out.println("enter second array row and columns");
		int row2 = sc.nextInt();
		int col2 = sc.nextInt();
		int[][] arr = new int[row][col];
		int[][] arr2 = new int[row2][col2];
		int[][] arr3 = new int[arr.length][arr[0].length];

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		for (int i = 0; i < row2; i++) {
			for (int j = 0; j < col2; j++) {
				arr2[i][j] = sc.nextInt();
			}
		}

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				arr3[i][j] = arr[i][j] + arr2[i][j];
			}
		}
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print(arr3[i][j]+ " " );
			}
			System.out.println();
		}
		
	}

}
