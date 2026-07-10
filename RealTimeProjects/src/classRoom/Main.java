package classRoom;

public class Main {
	public static void main(String[] args) {
		// 1. Create a person (This uses your Person class constructor)
		PersonDAO vish = new PersonDAO("Vish", 101);

		// 2. Set their status to present (Optional)
		vish.setPresent(true);

		// 3. Save to the database
		System.out.println("Attempting to save to database...");
		vish.saveToDatabase();

		// 4. Verify locally
		System.out.print("Local data: ");
		vish.display();
	}
}