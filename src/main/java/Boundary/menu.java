package Boundary;

import ADT.ListInterface;
import Control.TutorialGroupManagement;
import static Control.TutorialGroupManagement.emp;
import Entity.Student;
import Entity.TutorialGroup;
import java.util.Scanner;

/**
 *
 * @author Eric Tan
 */
public class menu {

    private static ListInterface<TutorialGroup> programeGroup = TutorialGroupManagement.programeGroup;
    private static ListInterface<Student> Stud = TutorialGroupManagement.Stud;
    private static ListInterface<Student> Stud1 = TutorialGroupManagement.Stud1;
    private static ListInterface<Student> Stud2 = TutorialGroupManagement.Stud2;
    private static ListInterface<Student> Stud3 = TutorialGroupManagement.Stud3;
    private static Scanner input = new Scanner(System.in);

    public static int menupage() {

        System.out.println("***************************************");
        System.out.println("*Tutorial Group Management Subsystem  *");
        System.out.println("*1. Modify Tutorial Group             *");
        System.out.println("*2. Modify Students                   *");
        System.out.println("*3. Combine the Tutorial Group        *");
        System.out.println("*4. Generate Report                   *");
        System.out.println("*0. Exit Subsystem                    *");
        System.out.println("***************************************");
        System.out.print("Enter choice (1..4): ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;

    }

    public static int modifytutGroup() {
        System.out.println("***********************************************");
        System.out.println("*Modify Tutorial Group                        *");
        System.out.println("*1. Add a new Tutorial Group                  *");
        System.out.println("*2. Remove a Tutorial Group                   *");
        System.out.println("*3. Display all Tutorial Group in the Programe*");
        System.out.println("*0. Back                                      *");
        System.out.println("***********************************************");
        System.out.print("Enter choice (1..3): ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;
    }

    public static int modifyStd() {
        System.out.println("**************************************************");
        System.out.println("*Modify Students                                 *");
        System.out.println("*1. Add a student to Tutorial Group              *");
        System.out.println("*2. Remove a student to Tutorial Group           *");
        System.out.println("*3. Change the students to others Tutorial Group *");
        System.out.println("*4. Display all student in the Tutorial Group    *");
        System.out.println("*0. Back                                         *");
        System.out.println("**************************************************");
        System.out.print("Enter choice (1..4): ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;
    }

    public static int combine() {
        System.out.println("**************************************************");
        System.out.println("*1. Number of Students                           *");
        System.out.println("*0. Back                                         *");
        System.out.println("**************************************************");
        System.out.print("Enter the criteria you want to follow to combine: ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;
    }

    public static int criteria() {
        System.out.println("**************************************************");
        System.out.println("*1. Less than 15 students                        *");
        System.out.println("*2. More than 15 students but less than 20       *");
        System.out.println("*0. Back                                         *");
        System.out.println("**************************************************");
        System.out.print("Enter the requirement you want to the number of student: ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;
    }

    public static int less15() {
        System.out.println("**************************************************");
        for (int i = 0; i < programeGroup.getLength(); i++) {
            if (programeGroup.getElement(i).getNumStd() <= 15) {
                System.out.println("*" + (i + 1) + ". " + programeGroup.getElement(i).getCode() + " less than 15 students" + "         *");
            } else {
                System.out.println("*" + (i + 1) + ". " + programeGroup.getElement(i).getCode() + " more than 15 students" + "         *");
            }

        }
        System.out.println("*0. Back                                         *");
        System.out.println("**************************************************");
        System.out.print("Please enter the first group you want to combine: ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;

    }

    public static int more15() {
        System.out.println("");
        for (int i = 0; i < programeGroup.getLength(); i++) {
            if (programeGroup.getElement(i).getNumStd() > 15 && programeGroup.getElement(i).getNumStd() <= 20) {
                System.out.println("" + (i + 1) + ". " + programeGroup.getElement(i).getCode() + " more than 15 students and less than 21 students" + "");
            } else {
                if (programeGroup.getElement(i).getNumStd() <= 15) {
                    System.out.println("" + (i + 1) + ". " + programeGroup.getElement(i).getCode() + " less than 15 students" + "");
                } else {
                    System.out.println("" + (i + 1) + ". " + programeGroup.getElement(i).getCode() + " more than 20 students" + "");
                }
            }
        }
        System.out.println("*0. Back                                         *");
        System.out.println("");
        System.out.print("Please enter the first group you want to combine: ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;

    }
    
    public static int less() {
        System.out.println("**************************************************");
        for (int i = 0; i < programeGroup.getLength(); i++) {
            if (programeGroup.getElement(i).getNumStd() <= 15) {
                System.out.println("*" + (i + 1) + ". " + programeGroup.getElement(i).getCode() + " less than 15 students" + "         *");

            } else {
                System.out.println("*" + (i + 1) + ". " + programeGroup.getElement(i).getCode() + " more than 15 students" + "         *");
            }

        }
        System.out.println("**************************************************");
        System.out.print("Please enter the second group you want to combine: ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;

    }

    public static int tutcombine() {
        System.out.print("Enter the requirement you want to the number of student: ");

        int choice = input.nextInt();
        System.out.println("");
        return choice;
    }

    public static int generateReport() {
        System.out.println("*");
        System.out.println("*Generate Report                              *");
        System.out.println("*1. Total students in a programe              *");
        System.out.println("*2. Total tutorial group in a programe        *");
        System.out.println("*0. Back                                      *");
        System.out.println("*");
        System.out.print("Enter choice (1..2): ");
        int choice = input.nextInt();
        System.out.println("");
        return choice;
    }

    public static void Report1() {
        System.out.println("=======================================================");
        System.out.println("          Tutorial Group Subsystem Report              ");
        System.out.println("=======================================================");
        System.out.printf("%-43s %-10s\n", "Description", "Total");
        System.out.println("-------------------------------------------------------");
        int total = Stud.getLength() + Stud1.getLength() + Stud2.getLength() + Stud3.getLength() + emp.getLength();
        System.out.printf("%-43s %-10s\n", "Total of Students in a Program", total);
        System.out.println("");
        System.out.println("                        END                            ");
        System.out.println("");
    }

    public static void Report2() {
        System.out.println("=======================================================");
        System.out.println("          Tutorial Group Subsystem Report              ");
        System.out.println("=======================================================");
        System.out.printf("%-43s %-10s\n", "Description", "Total");
        System.out.println("-------------------------------------------------------");
        int total = programeGroup.getLength();
        System.out.printf("%-43s %-10s\n", "Total Tutorial Group in a Program", total);
        System.out.println("");
        System.out.println("                        END                            ");
        System.out.println("");
    }
    
    
}
