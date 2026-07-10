package importstatment;

public class Book extends liberyItem {
	private int pages;
	public void setPages(int pages) {
		this .pages=pages;
	}
	public int getPages() {
		return pages;
	}
	Book(String title,int pages){
		super(title);
		this .pages= pages;
	}
	public void display() {
		System.out.println("title-->"+getTitle()+"\npages-->"+pages);
	}
}
