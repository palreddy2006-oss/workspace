package arrays;

public class PalindromincArray {
	public static boolean palindrom(int[] arr) {
		int start = 0;
		int end = arr.length - 1;
		while (start < end) {
			if (arr[start] == arr[end]) {
				start++;
				end--;
			} else {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		int[] arr = {1,2,4,2,1};
		boolean b = palindrom(arr);
		System.out.println(b);
	}

}
