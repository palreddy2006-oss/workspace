package arrays;

public class SecondMinimum {
	public static void main(String[] args) {
		int[] arr = {10,2,3,4,5,6};
		int min = arr[1];
		int secondMin= arr[0];
		for(int i = 0 ;i < arr.length;i++) {
			if(arr[i] < min) {
				secondMin = min;
				min = arr[i];
			}
			else if(arr[i] < secondMin && arr[i] != min) {
				secondMin = arr[i];
			}
			
		}
		

		System.out.println(secondMin);
	}

}
