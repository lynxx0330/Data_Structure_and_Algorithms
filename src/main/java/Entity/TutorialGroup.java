package Entity;

import ADT.List;
import ADT.ListInterface;
import DAO.StudentList;

/**
 *
 * @author Eric Tan
 */
public class TutorialGroup {

    private String code;
    private int maximumcap;
    private int numStd;
    private ListInterface<Student> Student = new StudentList().getstudList();    
    private ListInterface<Student> studentList;
    private List<AssignmentTeam> assignmentTeamList;
    
    

    public TutorialGroup(){
        this.code = null;
        this.maximumcap = 0;
        this.numStd = 0;
    }
    
    
    public TutorialGroup(String code , int maximumcap , int numStd) {
        this.code = code;
        this.maximumcap = maximumcap;
        this.numStd = numStd;
    }
    
    public TutorialGroup(String groupID, int maximumcap, int numStd, ListInterface<Student> studentList, 
            List<AssignmentTeam> assignmentTeamList) {

        this.code = groupID;
        this.maximumcap = maximumcap;
        this.numStd = numStd;
        this.studentList = studentList;
        this.assignmentTeamList = assignmentTeamList;
    }
    
    public TutorialGroup(String groupID, ListInterface<Student> studentList, 
            List<AssignmentTeam> assignmentTeamList) {

        this.code = groupID;
        this.studentList = studentList;
        this.assignmentTeamList = assignmentTeamList;
        this.maximumcap = 0;
        this.numStd = 0;
    }

    public int getMaximumcap() {
        return maximumcap;
    }

    public void setMaximumcap(int maximumcap) {
        this.maximumcap = maximumcap;
    }

    public ListInterface<Student> getStudent() {
        return Student;
    }

    public void setStudent(ListInterface<Student> Student) {
        this.Student = Student;
    }

    public ListInterface<Student> getStudentList() {
        return studentList;
    }

    public void setStudentList(ListInterface<Student> studentList) {
        this.studentList = studentList;
    }

    public List<AssignmentTeam> getAssignmentTeamList() {
        return assignmentTeamList;
    }

    public void setAssignmentTeamList(List<AssignmentTeam> assignmentTeamList) {
        this.assignmentTeamList = assignmentTeamList;
    }

    
    
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
    
    public int getmaximumcap() {
        return maximumcap;
    }

    public void setmaximumcap(int maximumcap) {
        this.maximumcap = maximumcap;
    }

    public int getNumStd() {
        return numStd;
    }

    public void setNumStd(int numStd) {
        this.numStd = numStd;
    }

    @Override
    public String toString() {
        return String.format("""
                             Tutorail code: %s
                             Maximum Capacity: %d
                             Number Of Student: %d
                             """, code, maximumcap,numStd);
    }
    
    
}
