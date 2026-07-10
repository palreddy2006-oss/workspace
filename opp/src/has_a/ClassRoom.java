package has_a;

public class ClassRoom {
	private int roomNumber;

	public void setRoomnumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public int getRoomnumber() {
		return roomNumber;
	}

	private int floorNumber;

	public void setFloornumber(int floorNumber) {
		this.floorNumber = floorNumber;
	}

	public int getFloornumber() {
		return floorNumber;
	}

	private Ac c;

	public void setC(Ac c) {
		this.c = c;
	}

	public Ac getC() {
		return c;
	}
		ClassRoom(int roomNumber,int floorNumber,Ac c){
			setFloornumber(floorNumber);
			setRoomnumber(roomNumber);
			setC(c) ;
		}
}
