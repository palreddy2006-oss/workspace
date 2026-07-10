package tryandcatch;

public class Terminate{
	public static void main(String[] args) {
		int a = 20;
		int b = 0;
		int[] arr = {0,1,2,3,4,5};
		try {
			System.out.println(arr[a] / arr[b]);
		} catch (ArithmeticException e) {
			System.out.println("divisible by 0 not possible");
		}catch(ArrayIndexOutOfBoundsException e2) {
			System.out.println("array out of Bound exception");
		}finally {
			System.exit(1);
			System.err.println("your code is running ");
		}

	}

}
