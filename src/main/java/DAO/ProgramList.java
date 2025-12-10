
package DAO;

import ADT.List;
import ADT.ListInterface;
import Entity.Programme;

/**
 *
 * @author lynxs
 */
public class ProgramList {
    private static ListInterface<Programme> programList = new List<>();

    public ProgramList() {
    }
    
    private static void addProgram(){
        programList.add(new Programme("Software Engineering", "RSW", 70.0, "FOCS"));
        programList.add(new Programme("Data Science", "RDS", 70.0, "FOCS"));
        programList.add(new Programme("Interactive Software Technology", "RST", 70.0, "FOCS"));
        programList.add(new Programme("Management Mathematics ", "RMM", 70.0, "FOCS"));
        programList.add(new Programme("Banking and Finance", "RBF", 70.0, "FAFB"));
        programList.add(new Programme("Accounting", "RAC", 70.0, "FAFB"));
        programList.add(new Programme("Business", "RAF", 70.0, "FAFB"));
    }
    private static void insertCourseIntoProgram(){
        Programme p = programList.find((Programme pr)-> pr.getProgrammeName().equals("Software Engineering"));
        if(p != null){
            String[] inC = {"Data Structure and Algorithm", "Descrete Mathematics", "English for Career Presentation", "Graphics Programming", "Research Method"};
            p.setInvolvedCourse(inC);
            
        }
        
        Programme q = programList.find((Programme pr)-> pr.getProgrammeName().equals("Data Science"));
        if(p != null){
            String[] inC2 = {"Data Structure and Algorithm", "English for Career Presentation", "Problem Solving and Programming", "Probability and Statistics"};
            q.setInvolvedCourse(inC2);
        }
        
        Programme r = programList.find((Programme pr)-> pr.getProgrammeName().equals("Accounting"));
        if(r != null){
            String[] inC3 = {"English for Tertiary Study", "Probability and Statistics", "Research Method"};
            r.setInvolvedCourse(inC3);
        }
    }


    public static ListInterface<Programme> getProgramList() {
        addProgram();
        insertCourseIntoProgram();
        programList.sort((Programme p1, Programme p2)-> p1.getProgrammeName().compareTo(p2.getProgrammeName()) < 0);
        return programList;
    }
    
}
