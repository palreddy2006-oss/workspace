package constructor;

public class Empolyee {

	int id;
	double salary;
	String name;
	String email;
	Empolyee(int id){
		this.id = id;
		//System.out.println(id);
	}
	Empolyee(int id,String name){
		this (id);
		this.name = name;
		//System.out.println("id-"+id+"name-"+name);
	}
	Empolyee(int id,String name,String email){
		this(id,name);
		this.email = email;
		//System.out.println(id+" "+name+" "+email);
	}
	Empolyee(int id,String name,String email,double salary){
		this(id,name,email);
		this.salary = salary;
		//System.out.println(id+" "+name+" "+email+" "+salary);
	}
	public void display() {
		System.out.println(id+" "+name+" "+email+" "+salary);
	}
	public void display(double salary) {
		System.out.println(salary);
	}
	
}
