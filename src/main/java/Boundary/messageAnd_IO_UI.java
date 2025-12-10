package Boundary;

import ADT.StackInterface;
import Control.CourseManagementSubsystem;
import Entity.Course;
import Entity.Faculties;
import Entity.Programme;
import Entity.Semester;
import Utility.UIMessage;
import java.util.Scanner;
import java.io.PrintStream;
import static Utility.UsefulInputFunctions.*;

/**
 *
 * @author lynxs
 */
public class messageAnd_IO_UI {
    //Print Character line

    public static void printLine(char c, int width) {
        for (int i = 0; i < width; i++) {
            sout.print(c);
        }
        sout.println("");
    }

    private static UIMessage uIM = new UIMessage();
    public static Scanner sin = new Scanner(System.in);
    public static PrintStream sout = System.out;

    //Course/Program/Faculty/Semester Setting
    public static Course createNewCourse() {
        printLine('=', 60);
        printMenuBar(CourseManagementSubsystem.progressbar);
        Course c = new Course();

        sout.println("\nADD A NEW COURSE\n");

        String newName = courseName();
        if (newName != null || newName != "") {
            c.setCourseName(newName);
        } else {
            sout.println("The provided name is empty.");
            createFail();
            return null;
        }

        String newCode = courseCode();
        if (newCode != null) {
            c.setCourseCode(newCode);
        } else {
            sout.println("There are a course existed with same Course code.");
            createFail();
            return null;
        }

        double creditHrs = creditHours();
        if (creditHrs > 0) {
            c.setCreditHours(creditHrs);
        } else {
            sout.println("The given credit Hour is insufficient. ( < 0)");
            createFail();
            return null;
        }

        double courseFee = courseFee();
        if (courseFee >= 0) {
            c.setCourseFees(courseFee);
        } else {
            sout.println("Course Fee shouldn't be negative.");
            createFail();
            return null;
        }

        c.setPreRequiries(preRequiries());  //Prerequires

        c.setDescription(description());   //Description

        sout.println(uIM.created("Course"));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException ex) {

        }

        return c;
    }

    public static Course modifyCourse(Course c) {
        printLine('=', 60);
        printMenuBar(CourseManagementSubsystem.progressbar);
        boolean exit = false;
        while (!exit) {
            String name = c.getCourseName();
            String code = c.getCourseCode();
            String desc = c.getDescription();
            String fees = String.format("%,.2f", c.getCourseFees());
            String ch = String.format("%.1f", c.getCreditHours());
            String f = String.join(", ", c.getFaculties());
            String pR = String.join(", ", c.getPreRequiries());
            String p = String.join(", ", c.getInvolvedProgramme());
            sout.printf("""
                   [ Course Modify ]
                   
                    [1] Course Name : %s
                    [2] Course Code : %s
                    [3] Course Credit Hours: %s
                    [4] Course Fees : %s
                    [5] Description : %s
                    [6] Pre-Requiries    : %s
                    [7] Involved Program : %s
                    [8] Involved Faculty : %s
                    
                    [0] Back and Save
                    
                    
                   """, name, code, ch, fees, desc, pR, p, f);
            int selection = inputInteger("Your Selection >> ");
            // validation intRange
            if(selection >= 0 && selection < 9){
                switch (selection) {
                    case 1 -> {
                        String newName = courseName();
                        if (newName != null || newName != "") {
                            c.setCourseName(newName);
                        } else {
                            modifyFail();
                        }
                    }
                    case 2 -> {
                        String newCode = courseCode();
                        if (newCode != null) {
                            c.setCourseCode(newCode);
                        } else {
                            modifyFail();
                        }
                    }
                    case 3 -> {
                        double creditHrs = creditHours();
                        if (creditHrs > 0) {
                            c.setCreditHours(creditHrs);
                        } else {
                            modifyFail();
                        }
                    }
                    case 4 -> {
                        double courseFee = courseFee();
                        if (courseFee >= 0) {
                            c.setCourseFees(courseFee);
                        } else {
                            modifyFail();
                        }
                    }
                    case 5 -> {
                        c.setDescription(description());
                    }
                    case 6 -> {
                        c.setPreRequiries(preRequiries());
                    }
                    case 7 -> {
                        c = involvedProgram(c);
                    }
                    case 8 -> {
                        c = involvedFaculty(c);
                    }
                    case 0 -> {
                        exit = true;
                    }
                }
            }
        }
        sout.print(uIM.modified("Course"));
        return c;
    }

    public static Programme createNewProgram() {
        printLine('=', 60);
        printMenuBar(CourseManagementSubsystem.progressbar);
        Programme p = new Programme();

        sout.println("\nADD A NEW PROGRAM\n");

        sout.print("Program Name : ");       //Program Name
        p.setProgrammeName(sin.nextLine());

        sout.print("Program Code : ");       //Program Code
        p.setProgrammeCode(sin.next());
        
        sout.print("Belongs Faculty : "); //bFaculty
        p.setbFaculty(sin.next());

        sout.print("Program Total Credit : ");       //Total Credit 
        p.setTotalCredit(sin.nextDouble());

        sout.println("\nNew Program Added.\n");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {

        }

        return p;
    }

    public static Semester assignNewSemester() {
        printLine('=', 60);
        printMenuBar(CourseManagementSubsystem.progressbar);
        sout.println("\nASSIGN NEW SEMESTER\n");

        sout.println("Is the semester start from today? (Y/N): ");
        String r = sin.next().toUpperCase();
        char a = r.charAt(0);

        //validate input
        if (a == 'Y') {
            sout.print("""
                       Scope of Semester:
                       [L] Long Semester
                       [S] Short Semester
                       
                       -->
                       """);
            r = sin.next().toUpperCase();
            a = r.charAt(0);
            //validation
            if (a == 'L') {
                Semester s = new Semester(true);
            } else {
                Semester s = new Semester(false);
            }
        }

        sout.print("\nPlease enter the study weeks for new semester: ");
        int weeks = sin.nextInt();
        sin.next(); //validation 0 < x < 14 
        sout.print("Please enter its start date in the format of (dd/mm/yyyy): ");
        String date = sin.next();               //in future

        Semester s = new Semester(weeks, date);

        sout.println("\nSemester Assigned");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {

        }
        return s;
    }

    public static Faculties createNewFaculty() {
        printLine('=', 60);
        printMenuBar(CourseManagementSubsystem.progressbar);

        String name, code;
        int departments;
        sout.println("\nADD NEW FACULTY\n");

        sout.print("\nPlease enter faculty's name: ");
        name = sin.next();

        sout.print("Please enter faculty's code: ");
        code = sin.next();

        sout.print("Please enter the number of department in this faculty: ");
        departments = sin.nextInt();
        sin.next();

        Faculties f = new Faculties(name, code, departments);
        sout.println("\nNew Faculty Added.\n");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {

        }

        return f;
    }

    //modify course  ###############Validation required
    private static String courseName() {
        int attempt = 3;
        String newName = "";
        while (attempt > 0 && (newName == "" || newName == null)) {
            newName = inputLine("Please enter a new Course Name: ");
            if (newName == null || newName == "") {
                sout.printf("""
                           The Name should not be empty.
                           Attempt : %d
                           """, attempt);
                attempt --;
            } else {
                sout.print("Name Recorded.\n");
                break;
            }
        }
        return newName;
    }

    private static String courseCode() {
        int attempt = 3;
        boolean exist = false;
        while (attempt > 0 && !exist) {
            String newCode = inputLine("Please enter a new Course Code: ");
            if (newCode != null || newCode != "") {
                if (CourseManagementSubsystem.courseList.find((Course c) -> c.getCourseCode().equals(newCode)) == null) {
                    return newCode;
                }
                sout.printf("""
                        There is a same Course Code existed.
                        Attempt : %d
                        """, attempt);
            }else{
                sout.printf("""
                            The entered code is empty.
                            Attempt : %d
                            """, attempt);
            }
            attempt--;
        }
        return null;
    }

    private static double creditHours() {
        boolean exit = false;
        int attempt = 3;
        while(!exit && attempt > 0){
            double newcredit = inputDouble("Please enter new Credit Hours: ");
            if(newcredit >= 0){
                return newcredit;
            }else{
                sout.printf("""
                             Credit Hour should not be 0;
                             Attempt : %d
                             """, attempt);
                attempt--;
            }
        }
        return -1;
    }

    private static double courseFee() {
        double newFees = 0;
        int attempt = 3;
        boolean sure = false;
        while (!sure && attempt > 0) {
            newFees = inputDouble("Please enter new Course Fees: ");
            if (newFees == 0) {
                sout.print("Are you sure the Course Fee is RM 0? (Y/N)");
                String s = sin.next();
                if (s.toUpperCase().charAt(0) == 'Y') {
                    return newFees;
                }
            } else if (newFees < 0) {
                sout.print("Course Fees cannot be less than 0.");
                attempt--;
            } else {
                return newFees;
            }
        }
        return -1;
    }

    private static String description() {
        String s = inputLine("Please enter new description for this class: ");
        return s;
    }

    private static String[] preRequiries() {
        String preR = inputLine("Please enter pre-Requiries (separate with ','): ");
        String[] reqList = preR.trim().split("\\s*,\\s*");
        return reqList;
    }

    private static Course involvedProgram(Course c) {
        sout.println("\n[ Avaliable Program ] ");
        sout.println("\nEnter number to remove or 'A' to add new.");
        for (int i = 0; i < c.getInvolvedProgramme().length; i++) {
            sout.print("[" + (i + 1) + "] " + c.getInvolvedProgramme()[i] + "\n");
        }
        String selection = inputLine("Your selection >> ");
            if(selection != "" || selection != null){
            char cs = selection.toUpperCase().charAt(0);
            //validation A+1~9;
            int removeP = cs - 48;
            if (cs == 'A') {  //add program
                CourseManagementSubsystem.addProgramToCourse(c);
            } else {          //remove Program
                for (int i = removeP; i < c.getAddedProgram(); i++) {  //remove program
                    c.getInvolvedProgramme()[i] = c.getInvolvedProgramme()[i + 1];
                }
                c.setAddedProgram(c.getAddedProgram() - 1);
            }
        }
        return c;
    }

    private static Course involvedFaculty(Course c) {
        sout.println("\n[ Avaliable Faculty ]");
        sout.println("\nEnter number to remove or 'A' to add new.");
        for (int i = 0; i < c.getJoinedFac(); i++) {
            sout.print("[" + (i + 1) + "] " + c.getFaculties()[i] + "\n");
        }
        sout.print("\nYour Selection >>");
        String selection = sin.next();
        char cs = selection.toUpperCase().charAt(0);
        //validation A+1~9
        int removeP = cs - 48;
        if (cs == 'A') {
            c = CourseManagementSubsystem.addFacultyToCourse(c);
        } else {
            for (int i = removeP; i < c.getJoinedFac(); i++) {
                c.getFaculties()[i] = c.getFaculties()[i + 1];
            }
            c.setJoinedFac(c.getJoinedFac() - 1);
        }
        return c;
    }

    //return feedback message
    public static void programAdded() {
        sout.println(uIM.added("Program"));

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {

        }
    }

    public static void programCreated() {
        sout.print(uIM.created("Program"));

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {

        }
    }

    public static void programRemoved() {
        sout.print(uIM.removed("Program"));

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {

        }
    }

    public static void programExisted() {
        sout.println("\nThere's exisit a Program with same Program Name.");
        sout.println(uIM.pressEnterKey());
        String i = sin.nextLine();
    }

    public static void courseExisted() {
        sout.println("\nThere's exisit a course with same course Name.");
        sout.println(uIM.pressEnterKey());
        String i = sin.nextLine();
    }

    public static void courseAdded() {
        sout.print(uIM.added("Course"));

        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {

        }
    }
    
    public static void courseRemoved() {
        sout.print(uIM.removed("Course"));
        
        try{
            Thread.sleep(1000);
        }catch (InterruptedException ex){
            
        }
    }

    public static void notFound(String s) {
        sout.printf("%s %s", s, uIM.notFound());
        sout.println(uIM.pressEnterKey());
        String n = sin.nextLine();
    }

    public static void modifyFail() {
        sout.print(uIM.modifyFail());
        sout.println(uIM.pressEnterKey());
        inputLine("");
    }
    
    public static void amendFail(){
        sout.print(uIM.fail("Amend"));
        sout.println(uIM.pressEnterKey());
        inputLine("");
    }
    
    public static void successfully(String s){
        sout.print(uIM.successful(s));
        sout.println(uIM.pressEnterKey());
        inputLine("");
    }

    public static void createFail() {
        sout.print(uIM.createFail());
        sout.println(uIM.pressEnterKey());
        String n = sin.nextLine();
    }

    public static void printMessage(String s) {
        sout.println(s);
    }

    public static void printMenuBar(StackInterface<String> s) {
        sout.print(s.getAllElement(" >> "));
    }

    //display detail
    public static void courseDetail(Course c) {
        printLine('=', 60);
        printMenuBar(CourseManagementSubsystem.progressbar);
        sout.printf("""
                     [ Course Detail ]
                     
                    %s
                    Involved Program : %s
                    Pre-Requireies: %s
                    Joined Faculty: %s
                    

                     """, c.toString(), String.join(", ", c.getInvolvedProgramme()), String.join(", ", c.getPreRequiries()), String.join(", ", c.getFaculties()));

    }

    public static void programDetail(Programme p) {
        printLine('=', 60);
        printMenuBar(CourseManagementSubsystem.progressbar);
        sout.printf("""
                     [ Course Detail ]
                     
                    %s
                    Involved Course : %s
                    

                     """, p.toString(), String.join(", ", p.getInvolvedCourse()));
    }

}
