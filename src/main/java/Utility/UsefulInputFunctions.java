
package Utility;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Justin Chan Lok Hang
 */
public class UsefulInputFunctions {
    private static final Scanner scanner= new Scanner(System.in);
    public static double inputDouble(String prompt){
      System.out.print(prompt);
      try{
          double d = scanner.nextDouble();
          scanner.nextLine();
          return d;
        } catch(InputMismatchException e){
          scanner.nextLine();
          System.err.println("Error: Please enter a valid decimal number. ");
          return inputDouble(prompt);
        }
    }
    
    public static int inputInteger(String prompt){
      System.out.print(prompt);
       try{
          int i = scanner.nextInt();
          scanner.nextLine();
          return i;
      } catch(InputMismatchException e){
          scanner.nextLine();
          System.err.println("Error: Please enter a valid integer number. ");
          return inputInteger(prompt);
      }
  }
    
    public static String inputLine(String prompt){
        System.out.print(prompt);
        return scanner.nextLine();
    }
      
      
}
