package object_manipulation;

public class Student {
	int rollNumber;
	String name;

	Student(int rollNumber, String name) {
		this.rollNumber = rollNumber;
		this.name = name;
	}
	public String toString() {
		return rollNumber+","+name+"\n";
	}

}
