package opp;

public class Circle {
	public double circumference(double radius) {
		double res = 2 * Math.PI  * radius;
		return res;
	}
	public double area(double radius) {
		double res2 = Math.PI  * Math.pow(radius , 2);
		return res2;
	}

}
