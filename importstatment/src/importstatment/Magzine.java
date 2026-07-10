package importstatment;

public class Magzine extends liberyItem{
	private int issueNumber;
	public void setIssuenumber(int issueNumber) {
		this .issueNumber = issueNumber;
	}
	public int getIssuenumber() {
		return issueNumber;
	}
	Magzine (String title,int issueNumber){
		super(title);
		this.issueNumber=issueNumber;
	}
	public void display() {
		System.out.println("title -- > "+getTitle()+"\nissuenumber --> "+issueNumber);
	}

}
