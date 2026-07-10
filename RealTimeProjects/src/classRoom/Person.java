package classRoom;

public class Person {
    private String name;
    private long rollNumber;
    private boolean isPresent;

    Person(String name, long rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.isPresent = false;
    }

    public void setPresent(boolean status) {
        this.isPresent = status;
    }

    public boolean isPresent() {
        return isPresent;
    }

    public void display() {
        String status = isPresent ? "Present" : "Absent";
        System.out.println("Roll: " + rollNumber + " | Name: " + name + " | Status: " + status);
    }

    // --- Added these getter methods so PersonDAO can access the data ---
    
    public String getName() {
        return name;
    }

    public long getRollNumber() {
        return rollNumber;
    }
}