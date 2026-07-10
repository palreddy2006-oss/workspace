package arrays;

import java.util.Arrays;

public class SelectionSorting {
	public static void main(String[] args) {
		int[] arr = { 13, 13, 34, 54, 64, 7, 8, 22, 30 };
		for (int i = 0; i < arr.length - 1; i++) {
			int min = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) {
					min = j;
				}
			}
			int temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}
		System.out.println(Arrays.toString(arr));
	}

}
