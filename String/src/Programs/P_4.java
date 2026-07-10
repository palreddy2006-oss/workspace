package Programs;

public class P_4 {
	public static boolean isPalindrome(String s) {
		String s2 = s.toLowerCase();
		int start = 0;
		int end = s2.length() - 1;
		while (start < end) {
			if (s2.charAt(start) != s2.charAt(end)) {
				return false;
			}
			start++;
			end--;
		}
		return true;
	}

	public static void main(String[] args) {
		String s = "madaM";
		boolean b = isPalindrome(s);
		System.out.println(b);

	}
}
