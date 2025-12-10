package Entity;

import ADT.List;
import ADT.ListInterface;
import java.io.Serializable;

/**
 *
 * @author lynxs
 */
public class Course implements Serializable{
    private String courseName;
    private String courseCode;
    private String[] preRequiries;
    private String description;
    private double creditHours;
    private double courseFees;
    
    private String[] involvedProgramme;
    private int addedProgram;
    private final int DEFAULT_NUM = 25;
    
    public final ListInterface<Student> mainStudents = new List<>();
    public final ListInterface<Student> electiveStudents = new List<>();
    public final ListInterface<Student> resitStudents = new List<>();
    public final ListInterface<Student> repeatStudents = new List<>();
    
    private String[] faculties;
    private int joinedFac;
    

    public Course(String courseName, String courseCode, String[] preRequiries, String description, double creditHours, double courseFees) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.preRequiries = preRequiries;
        this.description = description;
        this.creditHours = creditHours;
        this.courseFees = courseFees;
        this.addedProgram = 0;
        this.joinedFac = 0;
        this.involvedProgramme = new String[1];
        this.faculties = new String[1];
    }
    
    public Course(){
        this.courseName = "";
        this.courseCode = "";
        this.description = "No description Yet";
        this.creditHours = 0.0;
        this.courseFees = 0.00;
        this.addedProgram = 0;
        this.joinedFac = 0;
        this.involvedProgramme = new String[1];
        this.faculties = new String[1];
    }
    
    //setter and getter

    public int getDEFAULT_NUM() {
        return DEFAULT_NUM;
    }
    
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String[] getPreRequiries() {
        return preRequiries;
    }

    public void setPreRequiries(String[] preRequiries) {
        this.preRequiries = preRequiries;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(double creditHours) {
        this.creditHours = creditHours;
    }

    public double getCourseFees() {
        return courseFees;
    }

    public void setCourseFees(double courseFees) {
        this.courseFees = courseFees;
    }

    public int getAddedProgram() {
        return addedProgram;
    }

    public void setAddedProgram(int addedProgram) {
        this.addedProgram = addedProgram;
    }
    
    public String[] getInvolvedProgramme() {
        return involvedProgramme;
    }

    public void setInvolvedProgramme(String[] involvedProgramme) {
        if(involvedProgramme.length != 0){
            String[] sorted = new String[involvedProgramme.length];
            sorted[0] = involvedProgramme[0];
            for(int i = 0; i < involvedProgramme.length; i++){
                String key = involvedProgramme[i];
                int j = i - 1;
                while(j >= 0 && (key != null && (sorted[j].compareTo(key) > 0 ))){
                    sorted[j + 1] = involvedProgramme[j];
                    j -= 1;
                }
                sorted[j + 1] = key;
            }
            this.addedProgram = sorted.length;
            this.involvedProgramme = sorted;
        }else{
            this.addedProgram = 0;
            this.involvedProgramme = new String[0];
        }
    }    
    public String[] getFaculties() {
        return faculties;
    }

    public void setFaculties(String[] faculties) {
        if(faculties.length != 0){
        String[] sorted = new String[faculties.length];
        sorted[0] = faculties[0];
        for(int i = 1; i < faculties.length; i++){
            String key = faculties[i];
            int j = i - 1;
            while(j >= 0 && (key != null && (sorted[j].compareTo(key) > 0 ))){
                sorted[j + 1] = faculties[j];
                j -= 1;
            }
            sorted[j + 1] = key;
        }
        this.faculties = sorted;
        this.joinedFac = sorted.length;
        }else{
            this.faculties = new String[0];
            this.joinedFac = 0;
        }
    }

    public int getJoinedFac() {
        return joinedFac;
    }

    public void setJoinedFac(int joinedFac) {
        this.joinedFac = joinedFac;
    }

    //Overrides
    @Override
    public String toString() {
        return String.format("""
                             Course Name: %s
                             Course Code: %s
                             Credit Hour: %.1f
                             Course Fees: %,.2f
                             Description: %s
                             """, courseName, courseCode, creditHours, courseFees, description);
    }

    
    
    //functions
    public String toStringTable(){
        return String.format("%-34s %-11s %-33s", courseName, courseCode, description);
    }
    
    public String reportTable(){
        return String.format("%-43s %-10s %12.1f %,12.2f", courseName, courseCode, creditHours, courseFees);
    }
    
    public ListInterface<Student> getAllStudents(){
        return mainStudents.union(electiveStudents).union(resitStudents).union(repeatStudents);
    }
    
    
}
