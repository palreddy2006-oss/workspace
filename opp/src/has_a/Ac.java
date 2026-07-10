package has_a;

public class Ac {
	private String brand;
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getBrand() {
		return brand;
	}
	private double cost;
	public void setCost(double cost) {
		this.cost = cost;
	}
	public double getCost() {
		return cost;
	}
	private String type;
	public void setType(String type) {
		this.type = type;
	}
	public String getType() {
		return type;
	}
	Ac(String brand, double cost,String type){
		setBrand(brand);
		setCost(cost);
		setType(type);
	}
	public void start() {
		System.out.println("started");
	}
	public void stoped() {
		System.out.println("stoped");
	}
	
	
	
}
