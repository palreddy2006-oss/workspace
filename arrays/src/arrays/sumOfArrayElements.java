package arrays;

public class sumOfArrayElements {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,6};
		int sum =0;
		for(int a : arr) {
			sum= sum+a;
		}
		System.out.println(sum);

	}

}
