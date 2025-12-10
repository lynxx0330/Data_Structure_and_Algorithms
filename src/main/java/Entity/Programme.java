package Entity;

import ADT.List;
import ADT.ListInterface;


/**
 *
 * @author lynxs
 */
public class Programme {
    private String programmeName;
    private String programmeCode;
    private double totalCredit;
    
    private String[] involvedCourse; 
    private int addedCourse;
    
    private String bFaculty;
    private final int DEFAULT_NUM_PROGRAM = 25;
    
    private ListInterface<TutorialGroup> tutorialGroupList = new List<>();

    public Programme(String programmeName, String programmeCode, double totalCredit, String bFaculty) {
        this.programmeName = programmeName;
        this.programmeCode = programmeCode;
        this.totalCredit = totalCredit;
        this.bFaculty = bFaculty;
        this.addedCourse = 0;
        this.involvedCourse = new String[1];
    }

    public Programme() {
        this.programmeName = "";
        this.programmeCode = "";
        this.totalCredit = 0.0;
        this.bFaculty = "";
        this.addedCourse = 0;
        this.involvedCourse = new String[1];
    }

    public String getProgrammeName() {
        return programmeName;
    }

    public void setProgrammeName(String programmeName) {
        this.programmeName = programmeName;
    }

    public String getProgrammeCode() {
        return programmeCode;
    }

    public void setProgrammeCode(String programmeCode) {
        this.programmeCode = programmeCode;
    }

    public double getTotalCredit() {
        return totalCredit;
    }

    public void setTotalCredit(double totalCredit) {
        this.totalCredit = totalCredit;
    }

    public int getAddedCourse() {
        return addedCourse;
    }

    public void setAddedCourse(int addedCourse) {
        this.addedCourse = addedCourse;
    }
    
    public String[] getInvolvedCourse() {
        return involvedCourse;
    }

    public String getbFaculty() {
        return bFaculty;
    }

    public void setbFaculty(String bFaculty) {
        this.bFaculty = bFaculty;
    }

    public void setInvolvedCourse(String[] involvedCourse) {
        if(involvedCourse.length != 0){
            String[] sorted = new String[involvedCourse.length];
            sorted[0] = involvedCourse[0];
            for(int i = 0; i < involvedCourse.length; i++){
                String key = involvedCourse[i];
                int j = i - 1;
                while(j >= 0 && (key != null && (sorted[j].compareTo(key) > 0 ))){
                    sorted[j + 1] = involvedCourse[j];
                    j -= 1;
                }
                sorted[j + 1] = key;
            }
            this.addedCourse = sorted.length;
            this.involvedCourse = sorted;
        }else{
            this.addedCourse = 0;
            this.involvedCourse = new String[0];
        }
    }
    
    @Override
    public String toString() {
        return String.format("""
                             Program Name: %s
                             Program Code: %s
                             Belongs Faculty: %s
                             Total Credit: %.1f
                             
                             """, programmeName, programmeCode, bFaculty, totalCredit);
    }
    
    public String toSrtingTable(){
        return String.format("%-35s %12s %15s %15.1f", programmeName, programmeCode,bFaculty, totalCredit);
    }
    
}
