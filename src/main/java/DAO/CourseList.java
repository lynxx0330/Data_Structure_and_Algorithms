package DAO;

import ADT.List;
import ADT.ListInterface;
import Entity.Course;


/**
 *
 * @author lynxs
 */
public class CourseList {
    private static ListInterface<Course> courseList = new List<>();
    
    public CourseList(){
    }
    
    private static void readCourse(){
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
    }
    
    private static void addFacultyandProgram(){
        Course c = courseList.find((Course cs)-> cs.getCourseName().equals("Data Structure and Algorithm"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Software Engineering", "Data Science"});
            c.setFaculties(new String[]{"FOCS"});
        }
        c = courseList.find((Course cs)-> cs.getCourseName().equals("Descrete Mathematics"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Software Engineering"});
            c.setFaculties(new String[]{"FOCS"});
        }
        c = courseList.find((Course cs)-> cs.getCourseName().equals("English for Career Presentation"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Software Engineering", "Data Science"});
            c.setFaculties(new String[]{"FOCS"});
        }
        c = courseList.find((Course cs)-> cs.getCourseName().equals("Graphics Programming"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Software Engineering"});
            c.setFaculties(new String[]{"FOCS"});
        }
        c = courseList.find((Course cs)-> cs.getCourseName().equals("Research Method"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Software Engineering", "Accounting"});
            c.setFaculties(new String[]{"FOCS", "FAFB"});
        }
        c = courseList.find((Course cs)-> cs.getCourseName().equals("Problem Solving and Programming"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Data Science"});
            c.setFaculties(new String[]{"FAFB"});
        }
        c = courseList.find((Course cs)-> cs.getCourseName().equals("Probability and Statistics"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Data Science", "Accounting"});
            c.setFaculties(new String[]{"FOCS", "FAFB"});
        }
        c = courseList.find((Course cs)-> cs.getCourseName().equals("English for Tertiary Study"));
        if(c != null){
            c.setInvolvedProgramme(new String[]{"Accounting"});
            c.setFaculties(new String[]{"FAFB"});
        }
    }
    
    public static ListInterface<Course> getCourseList(){
        if(!courseList.isEmpty()) return courseList;
        readCourse();
        addFacultyandProgram();
        courseList.sort((Course c1, Course c2)-> c1.getCourseName().compareTo(c2.getCourseName()) < 0 );
        return courseList;
    }
    
}
