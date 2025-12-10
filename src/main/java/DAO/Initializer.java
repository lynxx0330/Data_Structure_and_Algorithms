
package DAO;

import ADT.List;
import ADT.ListInterface;
import Control.Central;
import Entity.Course;
import Entity.Student;



/**
 *
 * @author Justin Chan Lok Hang
 */
public class Initializer {

    private static final Central central = Central.getInstance();

    public static ListInterface<Course> initializeCourses() {
        return readCourse();
    }

    private static ListInterface<Course> readCourse() {
        ListInterface<Course> courseList = new List<>();
        courseList.add(new Course("Data Structure and Algorithm", "BACS2063", new String[]{"BACS2023"}, "Concept of building ADT", 3, 777));
        courseList.add(new Course("Descrete Mathematics", "BMMS2633", new String[]{"BAMS1613"}, "Math for logical thinking", 3, 777));
        courseList.add(new Course("English for Career Presentation", "BJEL2013", new String[]{""}, "Learning English for Career", 3, 777));
        courseList.add(new Course("Graphics Programming", "BACS2173", new String[]{""}, "Buiding graphical object with openGL", 3, 777));
        courseList.add(new Course("Research Method", "BACS2042", new String[]{""}, "Get to know how to plan a research", 2, 518));
        courseList.add(new Course("Problem Solving and Programming", "BACS1013", new String[]{""}, "Problem solving", 3, 777));
        courseList.add(new Course("INTRODUCTION TO COMPUTER SYSTEMS", "BACS1024", new String[]{""}, "Learn how computer works", 4, 777));
        courseList.add(new Course("Probability and Statistics", "BAMS1613", new String[]{""}, "Statistic mathematics", 3, 777));
        courseList.add(new Course("Web Design and Developement", "BAIT1023", new String[]{""}, "Design a interactable webpage", 3, 777));
        courseList.add(new Course("English for Tertiary Study", "BJEL1013", new String[]{""}, "Higher Level English", 3, 777));
        return courseList;
    }

    public static ListInterface<Student> initializeStudents() {
        
        
        ListInterface<Student> Stud = new List<>();
        Stud.add(new Student("Eric", "2301275",21, 55, 180));
        Stud.add(new Student("Tan Jia Cheng", "2300005",21,55, 180));
        Stud.add(new Student("Jason", "2301355",21,55, 180));
        Stud.add(new Student("Lee Hui Xin", "2203455",22,55, 180));
        Stud.add(new Student("Tan Boon Hong", "2356775",21,55, 180));
        Stud.add(new Student("Eric Tan Jia Cheng", "2301275",21,55, 180));
        Stud.add(new Student("Jason", "2301276",21,55, 180));
        Stud.add(new Student("Mark Yow", "2301277",21,55, 180));
        Stud.add(new Student("Jackson", "2301278",21,55, 180));
        Stud.add(new Student("Ron Holow", "2301279",21,55, 180));
        Stud.add(new Student("Ken Lee", "2301280",21,55, 180));
        Stud.add(new Student("Amber Thai", "2301281",21,55, 180));
        Stud.add(new Student("Luke Ski", "2301282",21,55, 180));
        Stud.add(new Student("Brillian", "2301283",21,55, 180));
        Stud.add(new Student("Ovoke Prince", "2301284",21,55, 180));
        Stud.add(new Student("Justin","2201234", 21, 120, 150));
        Stud.add(new Student("Mickey","2201235", 21, 110, 70));
        Stud.add(new Student("Xin Hui", "2201236", 21,100, 80));
        Stud.add(new Student("Kai Ying","2201237", 21, 140, 50));
        Stud.add(new Student("Dapherina","2201238",21, 100, 80));
                                        
        return Stud;
    }
}
