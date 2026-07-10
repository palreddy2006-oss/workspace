package has_a;

public class Class_Room_Driver {
	public static void main(String[] args) {
		ClassRoom c1 = new ClassRoom(501,7,new Ac("blueStar",12345.9,"central"));
		c1.getC().start();
		c1.getC().stoped();
		System.out.println(c1.getFloornumber());
		System.out.println(c1.getRoomnumber());
		System.out.println(c1.getC().getCost());
		System.out.println(c1.getC().getType());
		System.out.println(c1.getC().getBrand());
	}
}

