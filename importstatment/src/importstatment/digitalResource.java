package importstatment;

public class digitalResource extends liberyItem {
	private int fileSize;
	public void setFilesize(int fileSize) {
		this .fileSize = fileSize;
	}
	public int getFileSize() {
		return fileSize;
	}
	digitalResource(String title,int fileSize){
		super(title);
		
		this .fileSize=fileSize;
	}
	public void display() {
		System.out.println("title-->"+getTitle()+"\nfileSize-->"+fileSize);
	}
}
