package opp;

public class User_Logic_Class2 {

	public static void main(String[] args) {
		Empolyee e1 = new Empolyee();
		e1.name = "surya";
		e1.id = 1;
		e1.bloodGroup = "O+";
		e1.salary = 10000;
		e1.gender = "male";
		System.out.println(e1.name);
		System.out.println(e1.id);
		System.out.println(e1.salary);
		System.out.println(e1.bloodGroup);
		System.out.println(e1.gender);
		e1.doWork();
		e1.eatFood();
		e1.sleep();
		System.out.println("-----------------");
		Empolyee e2 = new Empolyee();
		e2.name = "roa";
		e2.id = 2;
		e2.bloodGroup = "O-";
		e2.salary = 12000;
		e2.gender = "male";
		System.out.println(e2.name);
		System.out.println(e2.id);
		System.out.println(e2.salary);
		System.out.println(e2.bloodGroup);
		System.out.println(e2.gender);
		e2.doWork();
		e2.eatFood();
		e2.sleep();
		System.out.println("-----------------");
		Empolyee e3 = new Empolyee();
		e3.name = "ramya";
		e3.id = 3;
		e3.bloodGroup = "B";
		e3.salary = 13000;
		e3.gender = "female";
		System.out.println(e3.name);
		System.out.println(e3.id);
		System.out.println(e3.salary);
		System.out.println(e3.bloodGroup);
		System.out.println(e3.gender);
		e3.doWork();
		e3.eatFood();
		e3.sleep();
		System.out.println("-----------------");
		
	}
}
