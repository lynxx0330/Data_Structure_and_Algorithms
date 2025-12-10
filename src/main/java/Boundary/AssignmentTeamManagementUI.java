
package boundary;

import static Utility.UsefulInputFunctions.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Sheng Foo
 */
public class AssignmentTeamManagementUI {
    
    // Menu & options
    
    public int getAssignTeamManageMenu() {
        
        System.out.println("");
        System.out.print(""" 
                         ===================================
                         ===  Assignment Team Management ===
                         ===================================""");  
        System.out.println("\n1. Create Assignment Team");
        System.out.println("2. Remove a assignment team");
        System.out.println("3. Amend assignment team details"); 
        System.out.println("4. Add student into assignment team"); 
        System.out.println("5. Remove student from assignment team");
        System.out.println("6. Merge assignment team");
        System.out.println("7. List assignment team for a tutotial group ");
        System.out.println("8. List student under an assignemnt team");
        System.out.println("9. Generate summary report");
        System.out.println("10. Exit\n");
        
        int choice=inputInteger("Enter your choice(1-10): ");
        return choice;
    }
    
    public int choiceAgain() {
        int choice=inputInteger("Enter your choice again(1-10) : ");
        return choice;
    }
    
    public int selectTutGroup() {
        System.out.println("""
                           =======================
                           = Tutorial Group List =
                           =======================
                           [1] RSW1S1G1
                           [2] RSW1S1G2
                           [3] RSW1S1G3
                           [4] RSW1S1G4
                           """);
        
        int choice = inputInteger("Enter a tutorial group to continue : ");
        return choice;
    }
    
    public int ammendOptions() {
        System.out.println("");
        System.out.print("""
                                ===================
                                =  Ammend Options =
                                ===================
                                [1] Assignment Team Name
                                [2] Assignment Topic
                                                            """);
        int choice = inputInteger("\nEnter the assignment team detail "
                + "you want to ammend : ");
        
        return choice;
    }
    
    public int addStudOpt() {
        System.out.print("""
                         =======================
                         = Add Student Options = 
                         =======================
                         [1] Add existing student to assignment team
                         [2] Add new student to assignment team
                           """);
        int choice = inputInteger("Enter the option you want (1-2): ");
        return choice;
    }
    
    public void printAssTeamListTitle() {
        System.out.println("");
        System.out.print("""
                 ========================
                 = Assignment Team List =
                 ========================
                 """);

    }
    

    
    public void printATListTitle(String tg) {
        System.out.println("");
        System.out.printf("""
                          ================================================
                          =       Assignment Team List in %s       =
                          ================================================
                          =   Assignment name   ===   Assignment Topic   = 
                          ================================================
                          """, tg);

    }
    
    //Main fuctions 

    public static int generateReport(){

        System.out.print("""
                   =======================
                   =   Generate Report   =
                   =======================
                   [1] Total assignment team under a tutorial group
                   [2] Total student in all assignment team under a tutorial group
                   [0] Back
                   
                   """);
        int selection = inputInteger("Your selection >> ");
        
        return selection;
    } 
    
    public void reportTitle() {
        System.out.println("Generate report -->");
    }

    // Report 1 & 2
        public void generateReport1(String tutGroup) {

            String time = time();
            String date = date();

            //print
            printBorder();
            reportTitle();

            printBorder();
            System.out.println("Date            : " + date);
            System.out.println("Time            : " + time);
            System.out.println("Tutorial Group  : " + tutGroup);
            System.out.print("""
                             ============================================================================
                             ==       Assignment Team       ==  Assignment Topic  == Number of Student ==
                             ============================================================================
                               """);
        }

        public void report1Total(String tutGroup, int totalTeam) {
            System.out.println("== Total Assignment Team (" + tutGroup + ") : " + totalTeam + "                                  ==");
            printBorder();
        }

        public void report2Total(String tutGroup, int totalStudent) {
            System.out.println("== Total Student (" + tutGroup + ") joined assignment team : " + totalStudent + "                               ==");
            printBorder();
        }
        public void endReport() {
            System.out.println("\n                                End Report");
            printBorder();
            pressAnyKeyToContinue();
        }
    
    //////////////
    
    // small functions & format 

    public void printBorder(){
        System.out.println("============================================================================");
    }
    
    
    public String date() {
        LocalDateTime date = LocalDateTime.now();
        
        //Format date
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        String fmtDate = date.format(dateFormat);
        return fmtDate;
    }
    
    public String time() {
        LocalDateTime time = LocalDateTime.now();
        
        //Format date
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        String fmtTime = time.format(timeFormat);
        return fmtTime;
    }
    
    public void printSysExitMessage() {
        System.out.println("Exiting system...");
        System.out.println("Exit system! Have a good day!");
    }
    
    public void pressAnyKeyToContinue(){
        inputLine("\nPress any key to continue.");
    }
    
    public int inputSelection(String prompt){
        return inputInteger(prompt);
    }
    
    public String inputAssTeamName() {
       return inputLine("\nEnter assignment team name: ");
    }
    
    public String inputAssTopic() {
       return inputLine("Enter Assignment Topic: ");
    }
    
    public String inputStudentID() {
        return inputLine("Enter student id: ");
    }
    
    public String inputIDToAdd() {
        return inputLine("Enter student id from the student exist in the tutorial group : ");
    }
    
    public String inputStudentName(){
        return inputLine("Enter student name: ");
    }
    
    public void printAssTeamAmmendedMessage(){
        System.out.println("\nAssignment team ammended!");
    }

    
    public void printAssTeamNotFoundErrorMessage(){
        System.err.println("Error: Assignment Team Not Found");
        inputLine("Press any key to continue. ");
    }

    public void printAssTeamAlreadyExistsInTheDatabaseErrorMessage(String name){
        System.err.println("Error: Assignment team with the name "+name+" already exists in the database.");
    }
    
    public void printStudentAlreadyExistsInTheDatabaseErrorMessage(String id){
        System.err.println("Error: Student with the id "+id+" already exists in the database.");
    }
    
    public void printStudentNotInThisAssGroupErrorMessage(String id){
        System.err.println("Error: Student with the id "+id+" is not in this assignment group.");
    }
    
    public void printStudentNotInThisTutGroupErrorMessage(String id){
        System.err.println("Error: Student with the id "+id+" is not in this tutorial group.");
    }
    
    public boolean shouldContinueAddingStudentToAssTeam(){
        return inputLine("Would you like to continue adding student to assignment team? "+""
            + "If yes, then please enter 'y'. Otherwise, enter anything else to go back to menu.")
            .equals("y");
    }
    
    public void printTutGroupNotFoundErrorMessage(){
        System.err.println("Error: Tutorial group don't exist.");
    }
    
    public void listAllAssTeam(String outputStr){
        printBorder();
        System.out.println("List of Assignment Team:\n" + outputStr);
        System.out.println("(Maximum 5 Assignment Team in a tutprial group)");
        printBorder();
    }
    
    public void printAssTeamNameAlreadyExistErrorMessage(String assTeam) {
        System.err.println("Error: Assignment team name "+assTeam+" is already exist.");
    }
    
    public void printStudentNotFoundErrorMessage(){
        System.err.println("Error: Student Not Found");
        inputLine("Press any key to continue. ");
    }
    
    public void printStudRemovedMsg(String id, String assTeam) {
        System.out.println("Student with id: " +id+ " in " 
                +assTeam+ " success to be removed!");
        inputLine("Press any key to continue. ");
    }
    
    public void printAssTeamRemovedSuccessMessage() {
        System.out.println("Assignemnt team success to be removed!");
        inputLine("Press any key to continue. ");
    }

        
    public void printStudentNotFoundInAssignmentTeamErrorMessage(){
        System.err.println("Error: Student Not Found in assignment team");
        inputLine("Press any key to continue. ");
    }
    
    public void printChoiceErrMessage() {
        System.err.println("Please enter the number between 1-10 !!!\n");
        inputLine("Press any key to continue. ");
    }
    
    public void printAssTeamCreateSuccessMessage() {
        System.out.println("Assignment team created!!!");
        inputLine("Press any key to continue. ");
    }
    
    public void printStudListTitle() {
        System.out.println("");
        System.out.print("""
                 ================
                 = Student List =
                 ================
                 """);
    }
    
    public void StListInATtitle(String assTeamName) {
        System.out.println("");
        System.out.printf("""
                 ==============================
                 =  Student List in %-10s=
                 ==============================
                 """,assTeamName);

    }
        

    
    public void printOptErrMsg() {
        System.err.println("Error : Please select a correct option!!!");
    }
    
    public void printStudAldExistInAssTeam() {
        System.err.println("Student already exist in this assignment team");
    }
    
    public int SelectAssTeamToDelete() {
        int choice = inputInteger("\nEnter the assignment team you want to remove : ");
        return choice;
    }
    
    public void printSelectionError() {
        System.out.println("\nSelection Error : Please do a correct selection!!!\n");
    }
    
    public int selectAssTeam(){
        int choice = inputInteger("Select assignment team : ");
        return choice;
    }
    public int selectStudToRemove(){
        int choice = inputInteger("Select student to remove : ");
        return choice;
    }
    
    public void printNotStudInATMsg() {
        System.out.println("No student exist in this assignment team yet.");
    }
    
    public void printNotATInTGMsg() {
        System.out.println("\n(No assignment team exist in this tutorial group yet.)");
    }
    
    public void printSelectMsg() {
        System.out.println("\nSelect 2 assignment team to merge together.");
    }
    
    public void printATMergeSuccessMsg() {
        System.out.println("Assignment team you selected merge successful!!!");
    }
    
    public String iptNewAtNameAftMerge() {
        return inputLine("\nEnter the new name for the new assignment team after merging : ");
    }
    
    public void printStudAddSuccessMsg() {
        System.out.println("Student add to assignment team successful!!!");
    }
}
