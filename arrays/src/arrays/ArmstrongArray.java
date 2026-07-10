package arrays;

public class ArmstrongArray {

	public static boolean isArmstrong(int num) {
		int originalNumber = num;
		int count = 0;
		int temp = num;
		while (temp != 0) {
			temp = temp / 10;
			count++;
		}
		int sum = 0;
		temp = num;
		while (temp != 0) {
			int lastDigit = temp % 10;
			int pow = 1;
			for (int j = 0; j < count; j++) {
				pow *= lastDigit;
			}
			sum += pow;
			temp /= 10;
		}
		return sum == originalNumber;
	}
	public static void main(String[] args) {
		int[] arr = { 1, 153, 370, 5, 9474, 8 };

		System.out.println("Armstrong in array:");
		for (int i = 0; i < arr.length; i++) {
			if (isArmstrong(arr[i])) {
				System.out.println(arr[i]);
			}
		}
	}
}