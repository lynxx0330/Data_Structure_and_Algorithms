package DAO;

import ADT.List;
import ADT.ListInterface;
import Entity.TutorialGroup;

/**
 *
 * @author Eric Tan
 */
public class TutgroupList {
    private static ListInterface<TutorialGroup> programeGroup = new List<>();

    public TutgroupList() {
        if(programeGroup.isEmpty()){
            readTutGroup();
        }
    }

    public void readTutGroup(){
        programeGroup.add(new TutorialGroup("TutorialGroup1",40,15));
        programeGroup.add(new TutorialGroup("TutorialGroup2",40,15));
    }
    
    public static ListInterface<TutorialGroup> gettutgroupList(){
        return programeGroup;
    }
    
}
