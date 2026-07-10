package constructor;

public class Bottle {
	 int price;
	 String color;
	 Bottle(int price,String color){
		 this .price= price;
		 this .color = color;
	 }
	 Bottle(int price){
		 this.price = price;
	 }
	 Bottle(String color){
		 this.color = color;
	 }
	 public void details() {
		System.out.println(color+ " ");
		System.out.println(price+ " ");
		 
	 }
}
