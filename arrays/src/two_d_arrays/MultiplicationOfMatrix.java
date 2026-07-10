package two_d_arrays;

public class MultiplicationOfMatrix {
	public static void main(String[] args) {
		int[][] arr = {{1,2,3} , {4,5,6}};
		int[][] arr2 = {{10,20,30} , {40,50,60}};
		int[][] res = new int[arr.length][arr2[0].length];
		for(int i = 0 ; i<arr.length ; i++) {
			for(int j = 0 ; j<arr[i].length ; j++) {
				for(int k =0 ;k < arr2.length ; k++) {
					res[i][j] += arr[i][k] * arr2[k][j];
				}
			 	res[i][j] = arr[i][j] + arr2[i][j];
			}
		}
		
		for(int i = 0 ; i<res.length ; i++) {
			for(int j = 0 ; j<res[0].length ; j++) {
				System.out.print(res[i][j] + " ");
			}
			System.out.println();
		}
		
	}
}
