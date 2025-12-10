package DAO;

import ADT.List;
import ADT.ListInterface;
import Entity.Student;

/**
 *
 * @author Eric Tan
 */
public class StudentList {
    private static ListInterface<Student>Stud = new List<>();
    private static ListInterface<Student>Stud1 = new List<>();
    private static ListInterface<Student>Stud2 = new List<>();
    private static ListInterface<Student>Stud3 = new List<>();
    
    public StudentList() {
        if(Stud.isEmpty()){
            readstud();
        }
        if(Stud1.isEmpty()){
            readstud1();
        }
        if(Stud2.isEmpty()){
            readstud2();
        }
        if(Stud3.isEmpty()){
            readstud3();
        }
    }

    
    public void readstud(){
        Stud.add(new Student("Eric", "2301275",21, 55, 180));
        Stud.add(new Student("Tan Jia Cheng", "2300005",21,55, 180));
        Stud.add(new Student("Jason", "2301355",21,55, 180));
        Stud.add(new Student("Lee Hui Xin", "2203455",22,55, 180));
        Stud.add(new Student("Tan Boon Hong", "2356775",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
    }
    
    public void readstud1(){
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud1.add(new Student("Eric", "2301275",21, 55, 180));
        Stud1.add(new Student("Tan Jia Cheng", "2300005",21,55, 180));
        Stud1.add(new Student("Jason", "2301355",21,55, 180));
        Stud1.add(new Student("Lee Hui Xin", "2203455",22,55, 180));
        Stud1.add(new Student("Tan Boon Hong", "2356775",21,55, 180));
    }
    
    public void readstud2(){

    }
    
    public void readstud3(){

    }
    
    public static ListInterface<Student> getstud3List(){
        return Stud3;
    }
    
    public static ListInterface<Student> getstud2List(){
        return Stud2;
    }
    
    public static ListInterface<Student> getstud1List(){
        return Stud1;
    }
    
    public static ListInterface<Student> getstudList(){
        return Stud;
    }
    
}
