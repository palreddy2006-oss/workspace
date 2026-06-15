package number_problems;

import java.util.Scanner;

public class Harshad_Number_1_To_100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a starting number:");
        int startNumber = sc.nextInt();
        
   

        for (int i = startNumber; i <= 100; i++) {
            int number = i;
            int sum = 0;

            while (number != 0) {
                int lastDigit = number % 10;
                sum = sum + lastDigit;
                number = number / 10;
            }

            if (i % sum == 0) {
                System.out.println(i);
            }
        }
        
         
    }
}