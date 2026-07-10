package opp;

public class User_Logic_class {
	public static void main(String[] args) {
		Blueprint_class s1 = new Blueprint_class();
		s1.name = "abhi";
		s1.id = 1;
		s1.marks = 99.99;
		System.out.println(s1.name);
		System.out.println(s1.id);
		System.out.println(s1.marks);
		s1.study();
		s1.playingGames();
		System.out.println("-----------");
		Blueprint_class s2 = new Blueprint_class();
		s2.name = "asdfg";
		s2.id = 2;
		s2.marks = 098.99;
		System.out.println(s2.name);
		System.out.println(s2.id);
		System.out.println(s2.marks);
		s2.study();
		s2.playingGames();
		System.out.println("-----------");
		Blueprint_class s3 = new Blueprint_class();
		s3.name = "qwer";
		s3.id = 3;
		s3.marks = 123.99;
		System.out.println(s3.name);
		System.out.println(s3.id);
		System.out.println(s3.marks);
		s3.study();
		s3.playingGames();
		System.out.println("-----------");

	}
}