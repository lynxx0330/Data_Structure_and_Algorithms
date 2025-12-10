
package Utility;
import java.util.Scanner;

/**
 *
 * @author Eric Tan
 */
public class Validation {
    private static Scanner input = new Scanner(System.in);
    
    
    public static String inValidChoice(){
        return "\nInvalid Choice\n";
    }
    
    public static String inValidSelection(){
        return "\nInvalid Selection\n";
    }
    
    public static void failchange(){
        System.out.println("This is the current Tutorial Group that Student exist!");
        System.out.println("Please enter again!");
    }
    
    public static String inValidNo(){
        return "\nInvalid Number";
    }
    
    public static void inValidCriteria(){
        System.out.println("This selection was no have any criteria! Please enter again!");
    }
    
    
    public static String validateStudentID() {
    String id;
    boolean isValid = false;
    do {
        id = input.next();
        // Add your validation criteria here
        // For example, you can check the length of the ID
        if (id.length() != 8) {
            System.out.println("Student ID must be 8 characters long. Please enter again: ");
        } else {
            isValid = true;
        }
    } while (!isValid);
        return id;
    }
    
    public static boolean isValidName(String name) {
    // You can add your validation logic here
        return !name.isEmpty(); // For example, ensuring it's not empty
    }

// Method to validate student age
    public static boolean isValidAge(int age) {
        // You can add your validation logic here
        return age >= 15 && age <= 40; // For example, ensuring it's within a reasonable range
    }      
    
    public static boolean isValidWeight(int weight){
        return weight > 30;
    }
    
    public static boolean isValidHeight(double height){
        return height >= 150 && height <= 190;
    }
}
