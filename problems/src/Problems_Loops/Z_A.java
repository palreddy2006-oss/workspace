package Problems_Loops;
import java.util.Scanner;
public class Z_A {
    public static void main(String[] args) {
    	System.out.println("Enter a letter");
       Scanner sc = new Scanner(System.in);
       char EndingLetter = sc.next().charAt(0);
       if(EndingLetter >= 65 && EndingLetter <= 90) {
       for(char n = EndingLetter;n >= 'A';n--) {
    	   System.out.println(n);
       }
      }else if(EndingLetter >= 97 && EndingLetter <= 122) {
          for(char n = EndingLetter;n >= 'a';n--) {
       	   System.out.println(n);
          }
      	}
}}