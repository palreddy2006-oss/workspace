package opp;

public class User_Logic_Bike {
	public static void main(String[] args) {
		Bike b1 = new Bike();
		b1.engineCc = 250;
		b1.purpose = "offroading";
		b1.usage = "dialy";
		b1.cost = 3400000;
		b1.bike();
		System.out.println("----------------------");
		Bike b2 = new Bike();
		b2.engineCc = 1000;
		b2.purpose = "sport";
		b2.usage = "weekly";
		b2.cost = 100000000;
		b2.bike();
		

	}
}
