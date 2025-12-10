package Entity;

import ADT.List;
import ADT.ListInterface;
import DAO.ProgramList;


/**
 *
 * @author lynxs
 */
public class Faculties {
    private String facName;
    private String facCode;
    private int facDepartments;
    
    private String[] avaliableCourses;
    private int involvedCourses;
    private final int DEFAULT_NUM_FACULTY = 10;
    
    ListInterface<Programme> programList = new List<>();

    //Constructor
    public Faculties(String facName, String facCode, int facDepartments) {
        this.facName = facName;
        this.facCode = facCode;
        this.facDepartments = facDepartments;
        this.involvedCourses = 0;
        this.avaliableCourses = new String[1];
    }

    //Setter Getter
    public String getFacName() {
        return facName;
    }

    public void setFacName(String facName) {
        this.facName = facName;
    }

    public String getFacCode() {
        return facCode;
    }

    public void setFacCode(String facCode) {
        this.facCode = facCode;
    }

    public int getFacDepartments() {
        return facDepartments;
    }

    public void setFacDepartments(int facDepartments) {
        this.facDepartments = facDepartments;
    }

    public String[] getAvaliableCourses() {
        return avaliableCourses;
    }  

    public void setAvaliableCourses(String[] avaliableProgram) {
        if(avaliableProgram.length != 0){
            String[] sorted = new String[avaliableProgram.length];
            sorted[0] = avaliableProgram[0];
            for(int i = 0; i < avaliableProgram.length; i++){
                String key = avaliableProgram[i];
                int j = i - 1;
                while(j >= 0 && (sorted[j].compareTo(key)) > 0 ){
                    sorted[j + 1] = avaliableProgram[j];
                    j -= 1;
                }
                sorted[j + 1] = key;
            }
            this.involvedCourses = sorted.length;
            this.avaliableCourses = sorted;
        }else{
            this.involvedCourses = 0;
            this.avaliableCourses = new String[0];
        }
    }

    public int getInvolvedCourses() {
        return involvedCourses;
    }

    public void setInvolvedCourses(int involvedCourses) {
        this.involvedCourses = involvedCourses;
    }

    public ListInterface<Programme> getProgramList() {
        return programList;
    }    

    public void setPorgramList(ListInterface<Programme> programList) {
        programList.sort((Programme p1, Programme p2)-> p1.getProgrammeName().compareTo(p2.getProgrammeName()) < 0);
        this.programList = programList;
    }
    
    public String toStringTable(){
        return String.format("%30s %10s %10d", facName, facCode, facDepartments);
    }

    @Override
    public String toString() {
        return String.format("""
                             Faculty Name: %s
                             Faculty Code: %s
                             Number Of Department(s): %d
                             Avaliable Courses: %s
                             """, facName, facCode, facDepartments, String.join(", ", avaliableCourses));
    }
    
    
}
