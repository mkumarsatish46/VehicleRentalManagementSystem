package util;
import java.util.Scanner;
public class InputValidator {
         public static int readInt(Scanner sc, String message) {
        	 while(true) {
        		 System.out.print(message);
        		 String input = sc.nextLine();
        		 
        		 try {
        			 return Integer.parseInt(input);
        		 }
        		 catch(NumberFormatException e) {
        			 System.out.println("Invalid input! Please Enter a valid number.");
        			 
        		 }
        	 }
         }
}
