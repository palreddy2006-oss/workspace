package Programs;

public class P_6 {
//count no of in given sentence 
	//find the longest word in given sentence
	//find the shortest word in given sentence
	//reverse each word in given sentence
	// write a program to check it is Anagram or not
	public static String isPresent(String s) {
		String res = "";
		for(int  i = 0 ; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(res.indexOf(ch) == -1){
				res = res + ch;
			}
		}
		return res;
	}
	public static void main(String[] args) {
		String s = "abhilashreddy";
		String s1 = isPresent(s);
		System.out.println(s1);
	}
}
