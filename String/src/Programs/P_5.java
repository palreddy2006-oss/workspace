package Programs;

public class P_5 {

	public static void main(String[] args) {

		String s = "abhilashreddy";
		String res = "";
		for (int i = 0; i < s.length(); i++) {
			boolean isDuplicate = false;
			for (int j = 0; j < i; j++) {
				if (s.charAt(i) == s.charAt(j)) {
					isDuplicate = true;
					break;
				}
			}
			if (!isDuplicate) {
				res = res + s.charAt(i);
			}
		}
		System.out.println(res);
	}

}
