package DAO;


import ADT.List;
import ADT.ListInterface;
import Entity.Student;



/**
 *
 * @author Sheng Foo
 */

public class StudentListAssignment {
    private static ListInterface<Student> studentList = new List<>();
    
    public StudentListAssignment() {
        readStudent();
    }
    
    public void readStudent() {
        studentList.add(new Student("23WMR00001","Justin", "RSW1S1G1"));
        studentList.add(new Student("23WMR00002","Henry", "RSW1S1G1"));
        studentList.add(new Student("23WMR00003","Jason", "RSW1S1G1"));
        studentList.add(new Student("23WMR00004","Amenda", "RSW1S1G1"));
        studentList.add(new Student("23WMR00005","Jackie", "RSW1S1G1"));
        
        studentList.add(new Student("23WMR00006","Handerson", "RSW1S1G2"));
        studentList.add(new Student("23WMR00007","Calvin", "RSW1S1G2"));
        studentList.add(new Student("23WMR00008","Tom", "RSW1S1G2"));
        studentList.add(new Student("23WMR00009","Jerry", "RSW1S1G2"));
        studentList.add(new Student("23WMR00010","Bruce", "RSW1S1G2"));
        
        studentList.add(new Student("23WMR00011","Lee","RSW1S1G3"));
        studentList.add(new Student("23WMR00012","Tan","RSW1S1G3"));
        studentList.add(new Student("23WMR00013","Ang","RSW1S1G3"));
        studentList.add(new Student("23WMR00014","Wong","RSW1S1G3"));
        studentList.add(new Student("23WMR00015","Zheng","RSW1S1G3"));

        studentList.add(new Student("23WMR00016","Lord","RSW1S1G4"));
        studentList.add(new Student("23WMR00017","Alan","RSW1S1G4"));
        studentList.add(new Student("23WMR00018","Alexander","RSW1S1G4"));
        studentList.add(new Student("23WMR00019","Zus","RSW1S1G4"));
        studentList.add(new Student("23WMR00020","Charles","RSW1S1G4"));
        
        studentList.add(new Student("23WMR00021","Cindy","RSW1S1G1"));
        studentList.add(new Student("23WMR00022","Cinderella","RSW1S1G1"));
        studentList.add(new Student("23WMR00023","Tony","RSW1S1G1"));
        studentList.add(new Student("23WMR00024","Ruby","RSW1S1G1"));
        studentList.add(new Student("23WMR00025","Steve","RSW1S1G1"));
        
        studentList.add(new Student("23WMR00026","Zeus","RSW1S1G2"));
        studentList.add(new Student("23WMR00027","Bobby","RSW1S1G2"));
        studentList.add(new Student("23WMR00028","Aries","RSW1S1G2"));
        studentList.add(new Student("23WMR00029","Taurus","RSW1S1G2"));
        studentList.add(new Student("23WMR00030","Jemini","RSW1S1G2"));
    }
    
    public static ListInterface<Student> getStudentList() {
        return studentList;
    }
}