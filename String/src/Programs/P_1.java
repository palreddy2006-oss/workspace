package Programs;

public class P_1 {
	//WRITEE A JAVA PROGRAM TO COUNT no of vowels
	public static void main(String[] args) {
		int count = 0;
		String s = "hihihihi";
		String vowels = "aeiouAEIOU";
		for (int i = 0; i< s.length() ; i++) {
			char ch = s.charAt(i);
			if(vowels.contains(ch+"")){
				count++;
			}
			
		}
		System.out.println(count);
	}
	
}
