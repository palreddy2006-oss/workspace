package Problems_Loops;
import java.util.Scanner;
public class A_Z {
    public static void main(String[] args) {
    	System.out.println("Enter a letter");
       Scanner sc = new Scanner(System.in);
       char StartingLetter = sc.next().charAt(0);
       if(StartingLetter >= 65 && StartingLetter <= 90) {
       for(char n = StartingLetter;n <= 'Z';n++) {
    	   System.out.println(n);
       }
      }else if(StartingLetter >= 97 && StartingLetter <= 122) {
          for(char n = StartingLetter;n <= 'z';n++) {
       	   System.out.println(n);
          }
      	}
       sc.close();
}}