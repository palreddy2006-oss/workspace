package Programs;

public class P_2 {
	public static void main(String[] args) {

		int count = 0;
		int count2 = 0;
		String s = "nnnnnnnnnn";
		String vowels = "aeiouAEIOU";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (vowels.contains(ch + "")) {

				count++;
			}
			if(!vowels.contains(ch + "")){
				count2++;
			}

		}
		System.out.println("no of vowels ---->" + count);
		System.out.println("no of consonents ---->" + count2);
	}

}
