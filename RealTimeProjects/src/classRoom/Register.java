
package classRoom;
import java.util.ArrayList;

public class Register {
    public static void main(String[] args) {
        ArrayList<Person> register = new ArrayList<>();

        
        register.add(new Person("Vish", 101));
        register.add(new Person("Alice", 102));
        register.add(new Person("Abhi", 103));

        register.get(0).setPresent(true); 
        register.get(1).setPresent(false); 
        register.get(2).setPresent(true); 

        System.out.println("--- Daily Attendance ---");
        for (Person student : register) {
            student.display();
        }
    }
}