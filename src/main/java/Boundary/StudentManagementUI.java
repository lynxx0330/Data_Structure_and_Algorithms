package Boundary;

import ADT.List;
import ADT.ListInterface;
import Control.Central;
import Entity.Course;
import Entity.Student;
import static Utility.UsefulInputFunctions.inputDouble;
import static Utility.UsefulInputFunctions.inputInteger;
import static Utility.UsefulInputFunctions.inputLine;


/**
 *
 * @author Justin Chan Lok Hang 
 */
public class StudentManagementUI {

    public int getMenuChoice() {
        System.out.println("\nMAIN MENU");
        System.out.println("0. Exit");
        System.out.println("1. Add new student");
        System.out.println("2. List all students");
        System.out.println("3. Remove a student.");
        System.out.println("4. Change student details.");
        System.out.println("5. See the courses a particular student registered for. ");
        System.out.println("6. Search students for registered courses.");
        System.out.println("7. Remove a student from a course (main, elective) registration.");
        System.out.println("8. Filters students for courses based on criteria.");
        System.out.println("9. Generate summary report of number of main, elective, resit and repeat students for each course. ");
        System.out.println("10. Generate summary report of courses based on their popularity in descending order.");
        int choice = inputInteger("Enter choice. ");
        System.out.println();
        return choice;
    }

    public int getMenuChoiceForChangeStudentDetails() {
        System.out.println("\nCHANGE STUDENT DETAILS MENU");
        System.out.println("0. Exit");
        System.out.println("1. Change student id.");
        System.out.println("2. Change student name.");
        System.out.println("3. Change student age.");
        System.out.println("4. Change student mass.");
        System.out.println("5. Change student height.");
        int choice = inputInteger("Enter choice. ");
        System.out.println();
        return choice;
    }

    public void printBorder() {
        System.out.println("===========================\n");
    }

    public void listAllStudents(String outputStr) {
        printBorder();
        System.out.println("List of Students:\n" + outputStr);
        printBorder();
    }

    public void listAllCourses(String outputStr) {
        printBorder();
        System.out.println("List of Courses:\n" + outputStr);
        printBorder();
    }

    public void printStudentDetails(Student student) {
        System.out.println("Student Details");
        System.out.println("Student ID:" + student.getStudID());
        System.out.println("Student name:  " + student.getStudName());
    }

    public void printCourseDetails(Course course) {
        System.out.println("Course Details");
        System.out.println("Course ID:" + course.getCourseCode());
        System.out.println("Course name:  " + course.getCourseName());
        System.out.println("Credit hours: " + course.getCreditHours());
        System.out.println("Number of students: " + course.getAllStudents().getLength());
    }

    public void printNumberOfStudentsForEachCourseType(Course course) {
        System.out.println("Number of main students: " + course.mainStudents.getLength());
        System.out.println("Number of elective students: " + course.electiveStudents.getLength());
        System.out.println("Number of resit students: " + course.resitStudents.getLength());
        System.out.println("Number of repeat students: " + course.repeatStudents.getLength());
    }

    public String inputStudentID() {
        return inputLine("Enter student id: ");
    }
    
    public String inputNewStudentID() {
        return inputLine("Enter the new id of the student: ");
    }
    
    

    public String inputCourseCode() {
        return inputLine("Enter course code: ");
    }

    public String inputCourseName() {
        return inputLine("Enter course name. ");
    }

    public String inputStudentName() {
        return inputLine("Enter student name: ");
    }
    
    public String inputNewStudentName() {
        return inputLine("Enter the new name of the student: ");
    }
    
    

    public int inputStudentAge(){
        return inputInteger("Enter student's age: ");
    }
    
   public int inputNewStudentAge(){
        return inputInteger("Enter the new age of the student: ");
    }
    
    
    
    public double inputStudentMass() {
        return inputDouble("Enter student mass in kg: ");
    }
    
    public double inputNewStudentMass() {
        return inputDouble("Enter the new mass (in kg) of the student: ");
    }
    
    

    public double inputStudentHeight() {
        return inputDouble("Enter student height in cm: ");
    }
    
    
    public double inputNewStudentHeight(){
        return inputDouble("Enter the new height (in cm) of the student. ");
    }
    
    

    public double inputMinimumMass() {
        return inputDouble("Enter minimum mass in kg: ");
    }

    public double inputMinimumHeight() {
        return inputDouble("Enter minimum height in cm: ");
    }

    public double inputMaximumMass() {
        return inputDouble("Enter maximimum mass in kg: ");
    }

    public double inputMaximumHeight() {
        return inputDouble("Enter maxmimum height in cm: ");
    }


    public String inputCourseType() {
        return inputLine("Enter course type (main/elective/resit/repeat): ");
    }

    public void printStudentBill(Student student) {
        ListInterface<Course> coursesThatTheStudentRegisteredFor = Central.getInstance().courses.filter((Course c)-> c.getAllStudents().contains(student));
                

        double total = 0;
        printBorder();
        System.out.println("Student bill\n");
        for (Course course : (List<Course>) coursesThatTheStudentRegisteredFor) {
            System.out.println("Course: " + course.getCourseName());
            System.out.println("Price: " + course.getCourseFees());
            System.out.println();
            total += course.getCourseFees();
        }

        System.out.println("Total: " + total);
        printBorder();
    }
    
    public void printAStudentMustBeInAtLeastOneCourseErrorMessage(){
         System.err.println("Error: A student must be in at least one course. ");
         inputLine("Press any key to continue. ");
    }

    public void printCourseNotFoundErrorMessage() {
        System.err.println("Error: Course Not Found");
        inputLine("Press any key to continue. ");
    }

    public void printStudentNotFoundErrorMessage() {
        System.err.println("Error: Student Not Found");
        inputLine("Press any key to continue. ");
    }

    public void printInvalidCourseTypeErrorMessage() {
        System.err.println("Error: Invalid Course Type");
        inputLine("Press any key to continue. ");
    }

    public void printAddingStudentToCourses() {
        System.out.println("Adding student to courses ...");
    }

    public void printTheTextNumberOfMainElectiveResitAndRepeatStudentsForEachCourse() {
        System.out.println("Number of main, elective, resit and repeat students for each course");
    }

    public void printTheTextListOfCoursesBasedOnTheirPopularityInDescendingOrder() {
        System.out.println("List of courses based on their popularity in descending order. ");
    }

    public void printTheTextListOfStudentsThatAreEligible() {
        System.out.println("List of students that are eligible");
    }

    public boolean shouldContinueAddingStudentToCourses() {
        return inputLine("Would you like to continue adding student to courses? " + ""
                + "If yes, then please enter 'y'. Otherwise, enter anything else.")
                .equals("y");

    }

    public void pressAnyKeyToContinue() {
        inputLine("Press any key to continue.");
    }
}
