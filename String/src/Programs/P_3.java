package Programs;

public class P_3 {
	public static void main(String[] args) {

		int count = 0;
		int count2 = 0;
		String s = "nnnnnnnnnn";
		String vowels = "1234567890";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (vowels.contains(ch + "")) {

				count++;
			}
			if(!vowels.contains(ch + "")){
				count2++;
			}

		}
		System.out.println("no of letters ---->" + count);
		System.out.println("no of numbers ---->" + count2);
	}

}
/* another way
 * 
 * for (int i = 0; i < s.length(); i++) 
 * { 
 * 		char ch = s.charAt(i); if (ch >= '0' && ch <= '9') 
 * {
 * 		count++; 
 * }
 */
