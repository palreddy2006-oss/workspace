package Programs;

import java.util.Arrays;

public class P_8 {
	public static void main(String[] args) {
		String s = "vijayawada is my home town";
		String[] words = s.split(" ");
		String smallest = "";
		int[] arr;
		for(int i =0 ;i < words.length ; i++) {
			
		}
		System.out.println(Arrays.toString(words));
		for (int i = 0; i < words.length; i++) {

			if (words[i].length() > smallest.length()) {
				smallest = words[i];
			}

		}

		System.out.println(smallest);
		System.out.println(smallest.length());
	}
}