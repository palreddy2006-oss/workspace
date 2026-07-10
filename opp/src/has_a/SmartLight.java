package has_a;

public class SmartLight {
	private String brand;
	public void setBrand(String brand) {
		this .brand=brand;
	}
	public String getBrand() {
		return brand;
	}
	private boolean isOn;
	
	public void setIson(boolean isOn) {
		this .isOn=isOn;
	}
	public boolean getIson() {
		return isOn;
	}
	
	SmartLight(String brand , Boolean isOn){
		setBrand(brand);
		setIson(isOn);
	}
	public void turnOn() {
		if(isOn == true) {
			System.out.println("the light is now on");
		}else {
			System.out.println("the light is now off");
		}
	}
	public void getStatus() {
		turnOn();
	}

	
}
