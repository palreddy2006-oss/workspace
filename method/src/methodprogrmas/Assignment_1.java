package methodprogrmas;

public class Assignment_1 {
	public static void TurnOnMainPower() {
		System.out.println("Main power is turned ON");
	}
	public void turnOnTV() {
		System.out.println("TV is now playing ");
	}
	public static void main(String[] args){	
		TurnOnMainPower();
		Assignment_1.TurnOnMainPower();
		Assignment_1 obj = new Assignment_1();
		obj.turnOnTV();
	}

}
