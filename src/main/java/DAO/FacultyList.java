package DAO;

import ADT.ListInterface;
import ADT.List;
import Control.CourseManagementSubsystem;
import Entity.Faculties;
import Entity.Programme;

/**
 *
 * @author lynxs
 */
public class FacultyList {
    private static ListInterface<Faculties> facultyList = new List<>();
    
    public FacultyList(){
        
    }
    
    private static void addFaculties(){
        facultyList.add(new Faculties("Computing and Information Technology", "FOCS", 5));
        facultyList.add(new Faculties("Accountancy, Finance and Business", "FAFB", 6));
        facultyList.add(new Faculties("Applied Science", "FOAS", 3));
        facultyList.add(new Faculties("Built Environment", "FOBE", 4));
        facultyList.add(new Faculties("Engineering and Technology", "FOET", 3));
    }
    
    private static void addProgramIntoFaculty(){
        Faculties fac = facultyList.find((Faculties f)-> f.getFacCode().equals("FOCS"));
        fac.setPorgramList(fac.getProgramList().union(CourseManagementSubsystem.programList.filter((Programme p)-> p.getbFaculty().equals("FOCS"))));
        
        Faculties  fab = facultyList.find((Faculties f)-> f.getFacCode().equals("FAFB"));
        fab.setPorgramList(fab.getProgramList().union(CourseManagementSubsystem.programList.filter((Programme p)-> p.getbFaculty().equals("FAFB"))));
        
        //...
    }

    public static ListInterface<Faculties> getFacultyList() {
        addFaculties();
        addProgramIntoFaculty();
        facultyList.sort((Faculties f1, Faculties f2)-> f1.getFacName().compareTo(f2.getFacName()) < 0);
        return facultyList;
    }
    
}
