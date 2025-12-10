
package Entity;

import ADT.List;
import ADT.ListInterface;

/**
 *
 * @author Sheng Foo
 */
public class AssignmentTeam extends TutorialGroup{
    
    private String assTeamName;
    private String assTopic;
    private ListInterface<Student> atStudentList = new List<>();
    private String studName;
    private String studID;
    
    public AssignmentTeam() {
        super.setCode("");
        super.setStudentList(new List<>());
        super.setAssignmentTeamList(new List<>());
        this.atStudentList = new List<>();
        this.assTeamName = "";
        this.assTopic = "";
        this.studID = "";
        this.studName = "";
    }

        
    public AssignmentTeam(String studName, String studID, String tutGroup, 
            String assTeam, String assTopic) {
        this.studName = studName;
        this.studID = studID;
        this.assTeamName = assTeam;
        this.assTopic = assTopic;
        super.setCode(tutGroup);
        super.setStudentList(new List<>());
        super.setAssignmentTeamList(new List<>());
        this.atStudentList = new List<>();
        
    }
    
    public AssignmentTeam(String assTeam,String groupID, ListInterface<Student> studentList,
            List<AssignmentTeam>assignmentTeamList) {
        super(groupID, studentList, assignmentTeamList);
        this.assTeamName = assTeam;
        this.atStudentList = new List<>();
        this.assTopic = "";
        this.studID = "";
        this.studName = "";
    }
    
    public AssignmentTeam(String assTeam, String assTopic, String groupID) {
        super.setStudentList(new List<>());
        super.setAssignmentTeamList(new List<>());
        this.atStudentList = new List<>();
        this.assTeamName = assTeam;
        this.assTopic = assTopic;
        super.setCode(groupID); 
        this.studID = "";
        this.studName = "";
    }

    public String getAssTeamName() {
        return assTeamName;
    }

    public void setAssTeamName(String assignTeam) {
        this.assTeamName = assignTeam;
    }

    public String getAssTopic() {
        return assTopic;
    }

    public void setAssTopic(String assTopic) {
        this.assTopic = assTopic;
    }

    public ListInterface<Student> getAtStudentList() {
        return atStudentList;
    }

    public void setAtStudentList(ListInterface<Student> atStudentList) {
        this.atStudentList = atStudentList;
    }

    public String getStudName() {
        return studName;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public String getStudID() {
        return studID;
    }

    public void setStudID(String studID) {
        this.studID = studID;
    }
    
    
 

    
}
