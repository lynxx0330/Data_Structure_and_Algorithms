import Control.CourseManagementSubsystem;
import Control.TutorialGroupManagement;
import Control.StudentManagement;
import static Utility.UsefulInputFunctions.inputInteger;
import control.AssignmentTeamManagement;
/**
 *
 * @author lynxs
 */
public class UniversityManagementSystem {

    private static void clearpage(){
        for(int i = 0; i < 40; i++){
            System.out.println("");
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        clearpage();
        boolean cor = true;
        
        StudentManagement s = new StudentManagement();
        CourseManagementSubsystem c = new CourseManagementSubsystem();
        TutorialGroupManagement m = new TutorialGroupManagement();
        AssignmentTeamManagement a = new AssignmentTeamManagement();
        int selection;
        while(cor){
            System.out.println("""
                               University Management System

                               [1] Student Management 
                               [2] Course Management
                               [3] Tutorial Group Management
                               [4] Assignment Team Management
                               [0] Exit

                               """);
        
            selection = inputInteger("Selection >> ");
            if(selection >= 0 && selection < 5){
                cor = true;
            }else{
                System.out.println("Invalid input.");
            }
        
            switch(selection){
                case 1->{
                    clearpage();
                    s.start();
                }
                case 2 ->{
                    clearpage();
                    c.start();
                }
                case 3 ->{
                    clearpage();
                    m.menu();
                }
                case 4 ->{
                    clearpage();
                    a.start();
                }
                case 0 ->{
                    cor = false;
                }
            }
        }
    }
}
