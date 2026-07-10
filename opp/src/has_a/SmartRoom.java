package has_a;

public class SmartRoom {
	private String roomName;
	public void setRoomname(String roomName) {
		this.roomName = roomName;
	}public String getRoomname() {
		return roomName;
	}
	private SmartLight light;
	public void setLight(SmartLight light) {
		this.light = light;
	}public SmartLight getlight() {
		return light;
	}
	SmartRoom(String roomName,SmartLight light){
		setRoomname(roomName);
		setLight(light);
	}
	public void enterRoom(){
		System.out.println("Entering "+roomName);
	}public void leavingRoom(){
		System.out.println("leaving "+roomName);
	}
}
