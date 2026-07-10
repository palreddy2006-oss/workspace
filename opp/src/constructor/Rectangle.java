package constructor;

public class Rectangle {
	int length;
	int breath;
	int height;
	int area;
	Rectangle(int length,int breath,int height){
		this .length = length;
		this .breath = breath;
		this .height = height;
		area = length*breath*height;
	
	}
	Rectangle(int length,int breath){
		this .length = length;
		this .breath = breath;
		area = length*breath;
		
		
	}
	/*
	 * public void area1() { if(height == 0) { height = 1; area =
	 * length*breath*height; System.out.println(area); }else { area =
	 * length*breath*height; System.out.println(area); } }
	 */

}
