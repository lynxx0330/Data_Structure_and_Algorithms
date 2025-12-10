package control;

import ADT.ListInterface;
import DAO.AssTeamList;
import DAO.StudentListAssignment;
import DAO.TutGroupListAssignment;
import DAO.atStudentList;
import Entity.AssignmentTeam;
import Entity.Student;
import Entity.TutorialGroup;
import boundary.AssignmentTeamManagementUI;

/**
 *
 * @author Sheng Foo
 */
public class AssignmentTeamManagement {

    private final AssignmentTeamManagementUI assTeamManageUI = new AssignmentTeamManagementUI();
    public static ListInterface<AssignmentTeam> assTeamList = new AssTeamList().getAssTeamList();
    public static ListInterface<TutorialGroup> tutGroupList = new TutGroupListAssignment().getTutGroupList();
    public static ListInterface<Student> studentList = new StudentListAssignment().getStudentList();
    public static ListInterface<AssignmentTeam> atStudentList = new atStudentList().getAtStudentList();
    
    public AssignmentTeamManagement() {


    }
    
    // int i = tutGroupList.getIndexOf("RSWY2S1G1);
//access tutgrp ListInterface<Student> studentList = tutGroupList.getElement(i).getStudentList

    
    public void start() {
        int choice;
        int tutGroupNum;
        String tutGroup = "";
        
        do {
            choice = assTeamManageUI.getAssignTeamManageMenu();
            System.out.println("");
            
            while(choice < 1 || choice > 10) {
                assTeamManageUI.printChoiceErrMessage();
                choice = assTeamManageUI.choiceAgain();
            }
            
            if(choice < 10 && choice >= 1 && choice != 9) {
                tutGroupNum = assTeamManageUI.selectTutGroup();
                tutGroup = getTutGroupID(tutGroupNum);
            }else{
                System.out.println("");
            }
            
            switch(choice) {
                case 1:             //done      
                    createAssTeam(tutGroup);
                    break;
                case 2:
                    removeAssTeam(tutGroup);
                    break;
                case 3:                 //done
                    
                    int opt = (printATUnderTGToSelect(tutGroup))-1;
        
                    String assTeam = assTeamList.getElement(opt).getAssTeamName();
                    int ammOpt = assTeamManageUI.ammendOptions();
                    
                    ammendAssTeamDetails(assTeam, ammOpt, tutGroup);
                    break;
                case 4:
                    int i = printATUnderTGToSelect(tutGroup);
                    listStudInTutGrp(tutGroup);
                    addStudToAssTeam(i,tutGroup);
                    break;
                case 5:
                    removeStudentFromAssTeam(tutGroup);
                    break;
                case 6:
                    mergeAssTeam(tutGroup);         //done
                    break;
                case 7:         //done
                    listAssTeamInTutGroup(tutGroup);
                    assTeamManageUI.pressAnyKeyToContinue();
                    break;
                case 8:     //done
                    listAssTeamInTutGroup(tutGroup);
                    listStudUnderAssTeam();
                    break;
                case 9:
                    getSummaryReport();             //done
                    break;
                case 10:
                    assTeamManageUI.printSysExitMessage();
                    break;
                default:
                    break;
            }
        }while (choice != 10);

    }
    
    //check available///////
    public boolean isAssTeamInDatabase(String AssTeam){
        return assTeamList.find((AssignmentTeam a)->(a.getAssTeamName() 
                == null ? AssTeam == null : a.getAssTeamName().equals(AssTeam)))!=null;
    }
    
    public boolean isStudentInDatabase(String id){
        return studentList.find((Student s)->s.getStudID()==id)!=null;
    }
    
    public boolean isStudInCorrectTutGroup(String id, String tutGroup){
        final String finalTutGroup = tutGroup;  //final variable use in lambda expression
        Student student = studentList.find((Student s)->s.getStudID().equals(id));

        return student.getTutGroup().equals(finalTutGroup);
    }
    
    public boolean isStudExistInAssTeam(String id) {
        AssignmentTeam at = atStudentList.find((AssignmentTeam a)->a.getStudID().equals(id));
        return at != null;
    }

    
    ////////////////////////
    
    //Main function : Assignment(team)
    public void createAssTeam(String tutGroup){
        
        listAssTeamInTutGroup(tutGroup);
        boolean exit = false;
        String name = "";
        
        while(!exit) {
            name = assTeamManageUI.inputAssTeamName();

            if (isAssTeamInDatabase(name)){
                assTeamManageUI.printAssTeamAlreadyExistsInTheDatabaseErrorMessage(name);
            }else{
                exit = true;
            }
        }
        String topic = assTeamManageUI.inputAssTopic();

        AssignmentTeam assTeam =new AssignmentTeam(name,topic,tutGroup);
        assTeamList.add(assTeam);
        
        System.out.println();
        assTeamManageUI.printAssTeamCreateSuccessMessage();
       
    }       //done
    
    public AssignmentTeam createNewAssTeam(String tutGroup){
        boolean exit = false;
        String name = "";

        while(!exit) {
            name = assTeamManageUI.iptNewAtNameAftMerge();
            
            if (isAssTeamInDatabase(name)){
                assTeamManageUI.printAssTeamAlreadyExistsInTheDatabaseErrorMessage(name);                return null;
            }else{
                exit = true;
            }
        }
        
        String topic = assTeamManageUI.inputAssTopic();
                
        AssignmentTeam assTeam =new AssignmentTeam(name,topic,tutGroup);
        
        return assTeam;
       
    }
    
    public void removeAssTeam(String tutGroup){

        // Remove assignment team in assTeamList
        ListInterface<AssignmentTeam> a = assTeamList.filter((AssignmentTeam at)->
                at.getCode().equals(tutGroup));
        int selection = printATUnderTGToSelect(tutGroup);
        
        if(selection > a.getLength() || selection == 0){
            while (selection > a.getLength() || selection == 0) {
                assTeamManageUI.printSelectionError();
                selection = printATUnderTGToSelect(tutGroup);
            }
        }
        int select = selection -1;
        
        AssignmentTeam NewAT = new AssignmentTeam();
        
        String assTeamName = a.getElement(select).getAssTeamName();
        assTeamList.remove((AssignmentTeam at2)->at2.getAssTeamName().equals(assTeamName));
        
        // Remove student in removed assignment team in atStudentList
        ListInterface<AssignmentTeam> delStudent = atStudentList.filter((AssignmentTeam as)->
                as.getAssTeamName().equals(assTeamName));
        
        int loop = delStudent.getLength();
        
        for(int i = 0; i < loop ; i++){
            final int element = i;
            
            AssignmentTeam delete = atStudentList.find((AssignmentTeam at3)->
                    at3.getAssTeamName().equals(delStudent.getElement(element).getAssTeamName()));
            
            int index = atStudentList.getIndexOf(delete);
            atStudentList.remove(index);
        }

        assTeamManageUI.printAssTeamRemovedSuccessMessage();

        
    }       //done
    
    public void ammendAssTeamDetails(String AssTeam, int ammendOpt, String tutGroup) {        
        AssignmentTeam assTeam = assTeamList.find((AssignmentTeam a)
                ->a.getAssTeamName().equals(AssTeam));
        
        ListInterface<AssignmentTeam> atStud = atStudentList.filter((AssignmentTeam at2)
                ->at2.getAssTeamName().equals(AssTeam));
        
        switch(ammendOpt) {
            case 1:
                String newName = assTeamManageUI.inputAssTeamName();
                //ammend assignment team name in assTeamList
                assTeam.setAssTeamName(newName);
                
                // ammend assignment team of a student in atStudentList
                for(int i = 0; i < atStud.getLength(); i++) {
                    atStud.getElement(i).setAssTeamName(newName);
                    
                    AssignmentTeam atNew = new AssignmentTeam(
                atStud.getElement(i).getStudName(),
                atStud.getElement(i).getStudID(),
                atStud.getElement(i).getCode(),newName,
                atStud.getElement(i).getAssTopic());
                    final int element = i;
                    AssignmentTeam oldAT = atStudentList.find((AssignmentTeam at4)->at4.getStudID().equals(atStud.getElement(element).getStudID()));
                    
                    int index = atStudentList.getIndexOf(oldAT);
                    atStudentList.replace(index, atNew);
                }
                break;
            case 2:
                String newTopic = assTeamManageUI.inputAssTopic();
                assTeam.setAssTopic(newTopic);
                
                // ammend assignment team of a student in atStudentList
                for(int i = 0; i < atStud.getLength(); i++) {
                    atStud.getElement(i).setAssTopic(newTopic);
                    
                    AssignmentTeam atNew = new AssignmentTeam(
                atStud.getElement(i).getStudName(),
                atStud.getElement(i).getStudID(),
                            
                atStud.getElement(i).getCode(),
                            atStud.getElement(i).getAssTeamName(),newTopic);
                    final int element = i;
                    AssignmentTeam oldAT = atStudentList.find((AssignmentTeam at4)->at4.getStudID().equals(atStud.getElement(element).getStudID()));
                    
                    int index = atStudentList.getIndexOf(oldAT);
                    atStudentList.replace(index, atNew);
                }
                break;
        }
        
        listATnameTopicInTG(tutGroup);
        assTeamManageUI.printAssTeamAmmendedMessage();
        assTeamManageUI.pressAnyKeyToContinue();
    }   //done
    
    public void mergeAssTeam(String tutGroup) {
        AssignmentTeam assTeam = createNewAssTeam(tutGroup);
        
        String atName = assTeam.getAssTeamName();
        String atTopic = assTeam.getAssTopic();
        
        assTeamManageUI.printSelectMsg();
        
        int selection1 = printATUnderTGToSelect(tutGroup) -1;
        
        String atName1 = assTeamList.getElement(selection1).getAssTeamName();
        ListInterface<AssignmentTeam> a = atStudentList.filter((AssignmentTeam at)->
                at.getAssTeamName().equals(atName1));
        
        assTeamList.remove(selection1);
        
        int selection2 = printATUnderTGToSelect(tutGroup) -1;
        
        String atName2 = assTeamList.getElement(selection2).getAssTeamName();
        ListInterface<AssignmentTeam> a2 = atStudentList.filter((AssignmentTeam at2)->
                at2.getAssTeamName().equals(atName2));
        
        assTeamList.remove(selection2);
        
        assTeamList.add(assTeam);
        
        int isEmpty = a.getLength();
        int isEmpty2 = a2.getLength();
        
        if(isEmpty != 0) {
            for(int i = 0; i < a.getLength(); i++) {
                a.getElement(i).setAssTeamName(atName);
                a.getElement(i).setAssTopic(atTopic);
            }
        }else {
            return;
        }
        
        if(isEmpty2 != 0) {
            for(int i = 0; i < a2.getLength(); i++) {
                a2.getElement(i).setAssTeamName(atName);
                a2.getElement(i).setAssTopic(atTopic);
            }
        }else {
            return;
        }
        
        assTeamManageUI.printATMergeSuccessMsg();
    }

    
    //////////////////////////
    
    //Main function : Assignment(student)
    public void addStudToAssTeam(int atSelect,String tutGroup) {

        AssignmentTeam a = assTeamList.getElement(atSelect);
        
        int studSelect = (assTeamManageUI.inputSelection("0. Exit\n\n"
                 +"Select a student exist in above student list : ")) -1;
        
        if(studSelect != -1) {
            
        ListInterface<Student> s = studentList.filter((Student st)->st.getTutGroup().equals(tutGroup));
        
        String studID = s.getElement(studSelect).getStudID();
        
        while(isStudExistInAssTeam(studID)){
                assTeamManageUI.printStudAldExistInAssTeam();
                assTeamManageUI.pressAnyKeyToContinue();
                listStudInTutGrp(tutGroup);
                studSelect = (assTeamManageUI.inputSelection("0. Exit\n\n"
                 +"Select a student exist in above student list : ")) -1;
                if(studSelect == -1){
                    return;
                }
                
                studID = studentList.getElement(studSelect).getStudID();
        }
        

        String name = s.getElement(studSelect).getStudName();
        String assTopic = a.getAssTopic();

        AssignmentTeam newAT = new AssignmentTeam(studID,name,tutGroup,a.getAssTeamName(),assTopic);
        
        atStudentList.add(newAT);
        assTeamManageUI.printStudAddSuccessMsg();

        System.out.println();
        }
    }

    
    public void removeStudentFromAssTeam(String tutGroup){

        listAssTeamInTutGroup(tutGroup);
        // User select assignment team to show student list inside
        int opt = (assTeamManageUI.selectAssTeam()) -1;
        listATstudentList(opt);
        
        String assTeam = assTeamList.getElement(opt).getAssTeamName();

        //User select student to delete
        ListInterface<AssignmentTeam> studList
                = atStudentList.filter((AssignmentTeam at)->at.getAssTeamName().equals(assTeam));
        
        int studRemove = assTeamManageUI.selectStudToRemove() -1;
        final int i = studRemove;
            
        AssignmentTeam delete = atStudentList.find((AssignmentTeam at3)->
                at3.getStudID().equals(studList.getElement(i).getStudID()));

        int index = atStudentList.getIndexOf(delete);
        atStudentList.remove(index);
        
        listATstudentList(opt);
        assTeamManageUI.printStudRemovedMsg(delete.getStudID(), assTeam);

    }
    
    //////////////////////////////////////
    
    public String getTutGroupID(int tutGroupNum) {
        String tutGroup = "";
        
        switch(tutGroupNum) {
            case 1:
                tutGroup = "RSW1S1G1";
                break;
            case 2: 
                tutGroup = "RSW1S1G2";
                break;
            case 3: 
                tutGroup = "RSW1S1G3";
                break; 
            case 4: 
                tutGroup = "RSW1S1G4";
            default:
                assTeamManageUI.printTutGroupNotFoundErrorMessage();
                break;                
        }
        return tutGroup;
    }
    
    //List / print
    public void listAssTeamInTutGroup(String tutGroup){
        ListInterface<AssignmentTeam> a = assTeamList.filter((AssignmentTeam at)->
                at.getCode().equals(tutGroup));
        
        assTeamManageUI.printATListTitle(tutGroup);
        
        if(a.getLength() != 0){
            for(int i = 0; i < a.getLength(); i++) {
                System.out.printf("[%2d] %-17s%-8s%s%n", i+1, 
                        a.getElement(i).getAssTeamName(),"===", 
                        a.getElement(i).getAssTopic());
            } 
        }else {
            assTeamManageUI.printNotATInTGMsg();
        }
        
    }       //done
    
    public void listATnameTopicInTG(String tutGroup) {
        ListInterface<AssignmentTeam> a = assTeamList.filter((AssignmentTeam at)->
                at.getCode().equals(tutGroup));
        
        assTeamManageUI.printATListTitle(tutGroup);
        
        if(a.getLength() != 0){
            for(int i = 0; i < a.getLength(); i++) {
                System.out.printf("[%2d] %-17s%-8s%s%n", i+1, 
                        a.getElement(i).getAssTeamName(),"===", 
                        a.getElement(i).getAssTopic());
            } 
        }else {
            assTeamManageUI.printNotATInTGMsg();
        }
        
    }

    public void listStudUnderAssTeam() {
        
        int opt = (assTeamManageUI.selectAssTeam()) -1;
        
        String AssTeam = assTeamList.getElement(opt).getAssTeamName();
        ListInterface<AssignmentTeam> studList
                = atStudentList.filter((AssignmentTeam at)->at.getAssTeamName().equals(AssTeam));

        int isEmpty = studList.getLength();
        
        if(isEmpty != 0) {
            for(int i = 0; i < studList.getLength(); i++) {
                System.out.printf("[%d] %n%s%n", i+1, " Name : "+studList.getElement(i)
                        .getStudName());
                System.out.printf(" %s%n","ID   : "+ studList.getElement(i).getStudID());
                System.out.println("");
            }
        }else {
            assTeamManageUI.printNotStudInATMsg();
        }
        assTeamManageUI.pressAnyKeyToContinue();
    }   //done
    
    public void listATstudentList(int opt) {
        String AssTeam = assTeamList.getElement(opt).getAssTeamName();
        ListInterface<AssignmentTeam> studList
                = atStudentList.filter((AssignmentTeam at)->at.getAssTeamName().equals(AssTeam));

        int isEmpty = studList.getLength();
        
        assTeamManageUI.StListInATtitle(AssTeam);
        if(isEmpty != 0) {
            for(int i = 0; i < studList.getLength(); i++) {
                System.out.printf("[%d] %n%s%n", i+1, " Name : "+studList.getElement(i)
                        .getStudName());
                System.out.printf(" %s%n","ID   : "+ studList.getElement(i).getStudID());
                System.out.println("");
            }
        }else {
            assTeamManageUI.printNotStudInATMsg();
        }
    }   //done
    
    public void listStudInTutGrp(String tutGroup) {
        ListInterface<Student> s = studentList.filter((Student st)->
                st.getTutGroup().equals(tutGroup));
        
        assTeamManageUI.printStudListTitle();
        for(int i = 0; i < s.getLength(); i++) {

            System.out.printf("[%d]%n%s%n", i+1, "Name : " + s.getElement(i).getStudName());
            System.out.printf("%s%n", "ID : " +s.getElement(i).getStudID());
            System.out.println("");
        }
    }

    public int printATUnderTGToSelect(String tutGroupID) {
        ListInterface<AssignmentTeam> a = assTeamList.filter((AssignmentTeam at)->
                at.getCode().equals(tutGroupID));
        
        assTeamManageUI.printATListTitle(tutGroupID);
        
        if(a.getLength() != 0){
            for(int i = 0; i < a.getLength(); i++) {
                System.out.printf("[%2d] %-17s%-8s%s%n", i+1, 
                        a.getElement(i).getAssTeamName(),"===", 
                        a.getElement(i).getAssTopic());
            } 
        }else {
            assTeamManageUI.printNotATInTGMsg();
        }
        
        int selection = assTeamManageUI.inputSelection("\nChoose an assignment team: ");
        
        return selection;
    }

    /////////////////
    
    //Report
    public void getSummaryReport() {

        int select = assTeamManageUI.generateReport();
        int tutGroupNum =0;
        String tutGroup = "";
        
        if(select != 0){
            switch(select){
                case 1 ->{
                    tutGroupNum = assTeamManageUI.selectTutGroup();
                    tutGroup = getTutGroupID(tutGroupNum);
                    report1(tutGroup);
                }
                case 2 ->{
                    tutGroupNum =assTeamManageUI.selectTutGroup();
                    tutGroup = getTutGroupID(tutGroupNum);
                    report2(tutGroup);
                }
            }
        }
    }
    
    public void report1(String tutGroup) {
        ListInterface<AssignmentTeam> a = assTeamList.filter((AssignmentTeam at)->
                at.getCode().equals(tutGroup));
        
        ListInterface<AssignmentTeam> assTeamStud = atStudentList.filter((AssignmentTeam at2)->
                at2.getCode().equals(tutGroup));
        
        //print 
        assTeamManageUI.generateReport1(tutGroup);

        
        for(int i = 0 ; i < a.getLength(); i++ ) {
            
            final String atName = a.getElement(i).getAssTeamName();
            
            ListInterface<AssignmentTeam> as = assTeamStud.filter((AssignmentTeam at3)->at3.getAssTeamName().equals(atName));
            
            System.out.printf("%s [%2d] %-22s %s %8s %12s %8s %11s%n", "==",i+1, atName,"==",a.getElement(i).getAssTopic(),"==",as.getLength(),"==");
        }
        
        assTeamManageUI.printBorder();
        int totalAssTeam = a.getLength();
        
        assTeamManageUI.report1Total(tutGroup,totalAssTeam);
        assTeamManageUI.endReport();
    }

    public void report2(String tutGroup) {
        ListInterface<AssignmentTeam> a = assTeamList.filter((AssignmentTeam at)->
                at.getCode().equals(tutGroup));
        
        ListInterface<AssignmentTeam> assTeamStud = atStudentList.filter((AssignmentTeam at2)->
                at2.getCode().equals(tutGroup));
        
        //print 
        assTeamManageUI.generateReport1(tutGroup);

        
        for(int i = 0 ; i < a.getLength(); i++ ) {
            
            final String atName = a.getElement(i).getAssTeamName();
            
            ListInterface<AssignmentTeam> as = assTeamStud.filter((AssignmentTeam at3)->at3.getAssTeamName().equals(atName));
            
            System.out.printf("%s [%2d] %-22s %s %8s %12s %8s %11s%n", "==",i+1, atName,"==",a.getElement(i).getAssTopic(),"==",as.getLength(),"==");
        }
        
        assTeamManageUI.printBorder();
        int totalStudent = assTeamStud.getLength();
        
        assTeamManageUI.report2Total(tutGroup,totalStudent);
        assTeamManageUI.endReport();
        
 
    }
    
    ////////////////

}
