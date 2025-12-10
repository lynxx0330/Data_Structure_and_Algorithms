
package DAO;

import ADT.List;
import ADT.ListInterface;
import Entity.AssignmentTeam;

/**
 *
 * @author User
 */
public class atStudentList {
    private static ListInterface<AssignmentTeam> atStudentList = new List<>();
    
    public atStudentList() {
        if(atStudentList.isEmpty()){
            readAtStudentList();
        }
    }
        
    public void readAtStudentList() {
        atStudentList.add(new AssignmentTeam("Justin","23WMR00001","RSW1S1G1","Team 1","DSA"));
        atStudentList.add(new AssignmentTeam("Henry","23WMR00002","RSW1S1G1","Team 1","DSA"));
        atStudentList.add(new AssignmentTeam("Jason","23WMR00003","RSW1S1G1","Team 1","DSA"));
        atStudentList.add(new AssignmentTeam("Amenda","23WMR00004","RSW1S1G1","Team 1","DSA"));
        atStudentList.add(new AssignmentTeam("Jackie","23WMR00005","RSW1S1G1","Team 1","DSA"));
        
        atStudentList.add(new AssignmentTeam("Handerson","23WMR00006","RSW1S1G2","Zero One","DSA"));
        atStudentList.add(new AssignmentTeam("Calvin","23WMR00007","RSW1S1G2","Zero One","DSA"));
        atStudentList.add(new AssignmentTeam("Tom","23WMR00008","RSW1S1G2","Zero One","DSA"));
        atStudentList.add(new AssignmentTeam("Jerry","23WMR00009","RSW1S1G2","Zero Two","DSA"));
        atStudentList.add(new AssignmentTeam("Bruce","23WMR00010","RSW1S1G2","Zero Two","DSA"));
        
    }
    
    public static ListInterface<AssignmentTeam> getAtStudentList() {
        return atStudentList;
    }
    
    
    
}
