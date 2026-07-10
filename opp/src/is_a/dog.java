package is_a;

public class dog {
	class Animal {
	    void sound() {
	        System.out.println("This animal makes a sound");
	    }
	}

	class Dog extends Animal {
	    // Overriding the sound method
	    @Override
	    void sound() {
	        System.out.println("The dog barks");
	    }
	}
}
