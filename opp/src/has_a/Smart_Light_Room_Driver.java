package has_a;

public class Smart_Light_Room_Driver {
	public static void main(String[] args) {
		SmartRoom person  = new SmartRoom("121",new SmartLight("bulb",true));
		SmartLight person2 = new SmartLight("bulb",true);
		person.enterRoom();
		person.getlight().getStatus();
		person.leavingRoom();
	}
}
