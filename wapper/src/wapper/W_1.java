package wapper;

public class W_1 {

	public static void main(String[] args) {
		int a = 10;
		Integer n = Integer.valueOf(a);//boxing
		System.out.println("boxing --->"+ n);
		int a1 = n.intValue();//auto Unboxing
		System.out.println("unboxing --->"+a1);
		
		
		Integer m = a;//auto boxing
		System.out.println("auto boxing -->"+m);
		int b = m;//auto Unboxing
		System.out.println("auto unboxing -->"+b);
		
		
		String s = "1234";
		int l = Integer.parseInt(s);
			System.out.println(l);	

	}
}
