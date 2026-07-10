package Programs;

import java.util.Arrays;

public class P_7 {
	public static void main(String[] args) {
		String s = "vijayawada is my home town";
		String[] words = s.split(" ");
		String longest = "";
		System.out.println(Arrays.toString(words));
		for (int i = 0; i < words.length; i++) {
			if (words[i].length() > longest.length()) {
				longest = words[i];
			}
		}
		System.out.println(longest);
		System.out.println(longest.length());
	}
}