package object_manipulation;

import java.util.Arrays;

public class School {
	public static void main(String[] args) {
		Student s = new Student(101,"abhi");
		Student s2 = new Student(102,"abhi2");
		Student s3 = new Student(103,"abhi3");
		Student s4 = new Student(104,"abhi4");
		Student[] students = new Student[4];
		students[0] = s;
		students[1] = s2;
		students[2] = s3;
		students[3] = s4;
		System.out.println(Arrays.toString(students));

	}
}
