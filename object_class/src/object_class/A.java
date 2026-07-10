package object_class;
class Student {
	int id;
	double marks;
	String name;
	Student(int id , double marks,String name){
		this.id =id;
		this.name= name;
		this.marks= marks;
	}
	public String toString() {
		return id + " , " + marks + " , " + name;
	}
}
public class A {
	public static void main(String[] args) {
		Student s = new Student (123,323.0,"asdfgbhn");
		System.out.println(s);
	}

}
