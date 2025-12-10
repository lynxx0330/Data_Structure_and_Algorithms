package Boundary;


import ADT.List;
import ADT.ListInterface;
import ADT.StackInterface;
import Control.CourseManagementSubsystem;
import Entity.Course;
import Entity.Faculties;
import Entity.Programme;
import Entity.Semester;
import java.io.PrintStream;
import static Utility.UsefulInputFunctions.*;

/**
 *
 * @author lynxs
 */
public class menuIO {
    private static ListInterface<Course> courseList = CourseManagementSubsystem.courseList;
    private static ListInterface<Programme> programList = CourseManagementSubsystem.programList;
    private static ListInterface<Faculties> facultyList = CourseManagementSubsystem.facultyList;
    public static StackInterface<String> progressbar = CourseManagementSubsystem.progressbar;
    public static PrintStream sout = System.out;
    
    private static int linewidth = 80;
    
    //Print Character line
    public static void printLine(char c, int width) {
        for (int i = 0; i < width; i++) {
            sout.print(c);
        }
        sout.println("");
    }
    
    //=============================== Menu ============================================
    public static int menuPage(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.print("""
                   =========================
                       COURSE MANAGEMENT   
                   =========================
                   
                   [1] Modify Courses
                   [2] Modify Program
                   [3] Search Course Offered in a semester
                   [4] List courses taken by different faculties
                   [5] List all course for a program
                   [6] Generate Reports
                   [0] Back
                   
                   """);
        int i = inputInteger("Your Selection >> ");
        //validation intRange
        return i;
    }
    
    //============================= Modify Course =====================================
    public static int modifyCourse(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        //0 display title
        System.out.print("""
                           ================================
                                     Modify Courses
                           ================================
                           
                           [1] Add a program to course
                           [2] Remove a Program from course
                           [3] Amend Course Detail for a program
                           [0] Back
                           
                           
                           """);
        int selection = inputInteger("Your selection >> ");
        //validation intRange
        return selection;
    }
    
    public static int selectCourse(ListInterface<Course> Clist){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.println("""
                     ======================
                        Avaliable Course
                     ======================
                     
                     """);
        sout.printf("    %-34s %-11s %-33s%n", "Course Name", "Course Code", "Description");
        //1 display course
        for(int i = 0; i < Clist.getLength(); i++){
            sout.println("[" + (i+1) + "] " + Clist.getElement(i).toStringTable());
        }
        
        //2 select course to be modify
        sout.print("""
                   [0] Back
                   
                   
                   """);
        int selection = inputInteger("Select a course >> "); 
        selection -= 1;
        //validation intRange
        
        return selection;
    }    
   
    public static int selectCourse(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.println("""
                     ======================
                        Avaliable Course
                     ======================
                     
                     """);
        sout.printf("    %-34s %-11s %-33s%n", "Course Name", "Course Code", "Description");
        //1 display course
        for(int i = 0; i < courseList.getLength(); i++){
            sout.println("[" + (i+1) + "] " + courseList.getElement(i).toStringTable());
        }
        
        //2 select course to be modify
        sout.print("""
                   [0] Back
                   
                   
                   """);
        int selection = inputInteger("Select a course >> ");
        selection -= 1;
        //validation intRange
        
        return selection;
    }
    
    //========================= Modify Program ========================================
    public static int avaliableProgram(){
        printLine('=', linewidth);
        sout.print("""
                   [1] Create a new program
                   [2] Add existing Program
                   [0] Back to Modify course
                   
                   
                   """);
        int selection = inputInteger("Your Selection >> ");
        selection -= 1;
        //validation intRange
        return selection;
    }
    
    public static int selectProgram(String s){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("""
                   ==============================================
                       Select a Program To %s
                   ==============================================
                   
                   """,s);
        sout.printf("    %-35s %12s %15s %15s%n", "Program Name", "Program Code", "Belongs Faculty","Program Credit");
        for(int i = 0; i < programList.getLength(); i++){
            sout.printf("[%d] %s%n", (i+1), programList.getElement(i).toSrtingTable());
        }
        
        sout.print("""
                   [0] Create a new Program / Back
                   
                   
                   """);
        int selection = inputInteger("Select a Program >> "); 
        selection -= 1;
        //validation intRange
        
        return selection;
    }
    
    public static int selectProgramInCourse(Course c){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("""
                   Course Name: %s
                   Course Code: %s
                   
                   Involved Program:
                   """, c.getCourseName(), c.getCourseCode());
        
        for(int i = 0; i < c.getAddedProgram(); i++){
            sout.println("[" + (i+1) + "] " + c.getInvolvedProgramme()[i]);
        }
        sout.print("""
                   [0] Back
                   
                   """);
        int selection = inputInteger("Your Selection >> ");
        selection -= 1;
        //validation intRange
        return selection;
    }
    
    public static int modifyProgram(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        //0 display title
        sout.print("""
                           ================================
                                     Modify Program
                           ================================
                           
                           [1] Add a new Course to program
                           [2] Add existing course to program
                           [3] Remove a Course from program
                           [0] Back
                           
                           
                           """);
        int selection = inputInteger("Your Selection >> "); 
        //validation intRange
        return selection;
    }    
    
    public static int modifyViewCourse(Course c){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("""
                    Course %s had been found.
                    
                    [1] Modify Course
                    [2] View Course Detail
                    [0] Back
                    
                    """, c.getCourseName());
        int selection = inputInteger("Your Selection >> ");
        //validation intRnage
        return selection;
    }
    
    public static boolean addCourseToProgram(){
        char c = ' ';
        String s = inputLine("Are you sure to add the course to the program? (Y/N): ").toUpperCase();
        if(s != null){
            c = s.charAt(0);
        }
        //validation YN
        return c == 'Y';
    }
    
    public static int selectCourseInProgram(Programme p){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("""
                   Program Name: %s
                   Program Code: %s
                   
                   Involved Course:
                   """, p.getProgrammeName(), p.getProgrammeCode());
        for(int i = 0; i < p.getAddedCourse(); i++){
            sout.println("[" + (i+1) + "] " + p.getInvolvedCourse()[i]);
        }
        sout.print("""
                    [0] Back
                    
                    """);
        int selection = inputInteger("Your Selection >> ");
        selection -= 1;
        //validation intRange 
        return selection;
    }
    
    public static String keyWordSearch(String sem, String search){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("""
                    Semester %s
                    [ Please Enter keyword to search for %s ]
                    [0] Back
                    
                    """, sem, search);
        String keyword = inputLine(">> ");
        return keyword;
    }
    
    //---- 
    
    public static int selectCourseFaculty(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.print("""
                   [1] Display Courses involved in Faculty
                   [2] Display Faculties involved in Course
                   [0] Back
                   
                   """);
        int selection = inputInteger("Your Selection >> ");
        //validation intRnage
        
        return selection;
    }
    
    public static int selectFaculty(){
        printLine('=', 60);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.print("""
                    ========================
                        Select a Faculty
                    ========================

                    """);
        sout.printf("     %30s 14%s 22%s", "Faculty Name", "Faculty Code", "Number of Department");
        for(int i = 0; i < facultyList.getLength(); i++){
            sout.println("[" + (i+1) + "] " + facultyList.getElement(i).toStringTable());
        }
        int selection = inputInteger("\n\nYour Selection >> ");
        selection -= 1;
        //validation intRange
        return selection;       
    }
    
    
    // display
    public static void courseInvolveFac(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("%-35s %s%n", "Course Name", "Involved Faculty");
        for(int i = 0; i < courseList.getLength(); i++){
            String name = courseList.getElement(i).getCourseName();
            String faculty = String.join(", ", courseList.getElement(i).getFaculties());
            sout.printf("%-35s %s%n", name, faculty);
        }
        inputLine("\n\nPress any key to continue... ");
    }
    
    public static void facultyInvolveCou(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("%-35s %s%n", "Faculty", "Involved Course");
        for(int i = 0; i < facultyList.getLength(); i++){
            String name = facultyList.getElement(i).getFacName();
            String course = String.join(", ", facultyList.getElement(i).getAvaliableCourses());
            sout.printf("%-35s %s%n", name, course);
        }
        inputLine("\n\nPress any key to continue... ");
    }
    
    public static void courseInvolvedProgram(Course c){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.printf("""
                   Course Name: %s
                   Course Code: %s
                   
                   Involved Program:
                   """, c.getCourseName(), c.getCourseCode());
        for(int i = 0; i < c.getAddedProgram(); i++){
            sout.println("[" + (i+1) + "} " + c.getInvolvedProgramme()[i]);
        }
        inputLine("\n\nPress any key to continue... ");
        
    }
    
    
    public static int generateReport(){
        printLine('=', linewidth);
        messageAnd_IO_UI.printMenuBar(progressbar);
        sout.print("""
                   =======================
                       Generate Report
                   =======================
                   
                   [1] Total Course Fees of a Program in semester 
                   [2] Average Credit Hours for a Program in semester
                   [0] Back
                   
                   
                   """);
        int selection = inputInteger("Your selection >> ");
        
        return selection;
    }           //modify required ###############
    
    
    public static void generateReport1(Semester sem) {
        //1.select a program
        //2.filter the course with given program name
        //3.display all the course and calculate the total fees for the given program
        double totalFee = 0;
        int selecP = selectProgram("Generate Report");
        if(selecP != -1){
            Programme p = programList.getElement(selecP);
            ListInterface<Course> cList = new List<>();
            
            for(int i = 0; i < p.getInvolvedCourse().length; i++){
                String name = p.getInvolvedCourse()[i];
                if(name != null){
                    Course course = courseList.find((Course c)-> c.getCourseName().equals(name));
                    if(course != null){
                        cList.add(course);
                        totalFee += course.getCourseFees();
                    }
                }
            }
            
            //Display =====================================================================================
            //width = 80
            printLine('=', linewidth);
            sout.printf("""
                        %s
                    
                        """, sem.toString());
            printLine('-', linewidth);
            sout.printf("%19s%42s%19s\n", "","TOTAL COURSE FEES OF A PROGRAM IN SEMESTER", "");
            printLine('-', linewidth);
            sout.printf("Program Detail: \n%s", p.toString());
            printLine('-', 80);
            sout.printf("%-43s %-10s %12s %12s\n", "Course Name", "Course Code", "Credit Hours", "Course Fees");
            for(int i = 0; i < cList.getLength(); i++){
                Course c = cList.getElement(i);
                sout.printf("%s%n",c.reportTable());
            }
            sout.println("");
            sout.printf("%67s %12s\n", "", "============");
            sout.printf("%54s %-12s %,12.2f\n\n\n", "", "Total Fee RM", totalFee);
            sout.printf("%33s%14s%33s\n", "","END OF REPORT-","");
            printLine('=', linewidth);
            
            inputLine("Press Any Key To Continue");
        }
    }

    public static void generateReport2(Semester sem) {
        double averageHour = 0;
        int selecP = selectProgram("Generate Report");
        if(selecP != -1){
            Programme p = programList.getElement(selecP);
            ListInterface<Course> cList = new List<>();
            
            for(int i = 0; i < p.getInvolvedCourse().length; i++){
                String name = p.getInvolvedCourse()[i];
                if(name != null){
                    Course course = courseList.find((Course c)-> c.getCourseName().equals(name));
                    if(course != null){
                        cList.add(course);
                        averageHour += course.getCreditHours();
                    }
                }
            }
            averageHour /= p.getInvolvedCourse().length;
            
            //Display =====================================================================================
            //width = 80
            printLine('=', linewidth);
            sout.printf("""
                        %s
                    
                        """, sem.toString());
            printLine('-', linewidth);
            sout.printf("%17s%46s%17s\n", "","AVERAGE CREDIT HOURS FOR A PROGRAM IN SEMESTER", "");
            printLine('-', linewidth);
            sout.printf("Program Detail: \n%s", p.toString());
            printLine('-', 80);
            sout.printf("%-43s %-10s %-12s %12s\n", "Course Name", "Course Code", "Credit Hours", "Course Fees");
            for(int i = 0; i < cList.getLength(); i++){
                Course c = cList.getElement(i);
                sout.printf("%s%n",c.reportTable());
            }
            sout.println("");

            sout.printf("%-24s %-12.1f %42s\n\n\n", "Average Credit Hours :", averageHour, "");
            sout.printf("%33s%14s%33s\n", "","END OF REPORT-","");
            printLine('=', linewidth);
            
            inputLine("Press Any Key To Continue");
        }
    }

}
