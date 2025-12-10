
package DAO;
import ADT.List;
import ADT.ListInterface;
import Entity.TutorialGroup;

/**
 *
 * @author Sheng Foo
 */
public class TutGroupListAssignment {
    private static ListInterface<TutorialGroup> tutGroupList = new List<>();
    
    public TutGroupListAssignment() {
        if(tutGroupList.isEmpty()){
            readTutGroup();
        }
    }
    
    public void readTutGroup() {
        tutGroupList.add(new TutorialGroup("RSW1S1G1", 40, 15));
        tutGroupList.add(new TutorialGroup("RSW1S1G2", 40, 15));
        tutGroupList.add(new TutorialGroup("RSW1S1G3", 40, 15));
        tutGroupList.add(new TutorialGroup("RSW1S1G4", 40, 15));


    }
    
    public static ListInterface<TutorialGroup> getTutGroupList() {
        return tutGroupList;
    }
}
 