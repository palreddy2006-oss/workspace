package importstatment;

public class liberyItem {

	private String title;

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitle() {
		return title;
	}

	liberyItem(String title) {
		setTitle(title);
	}

	public void Display() {
		System.out.println(title);
	}
}
