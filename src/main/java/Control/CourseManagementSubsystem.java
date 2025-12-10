package Control;

import ADT.List;
import ADT.ListInterface;
import ADT.Stack;
import ADT.StackInterface;
import Boundary.menuIO;
import Boundary.messageAnd_IO_UI;
import DAO.CourseList;
import DAO.FacultyList;
import DAO.ProgramList;
import Entity.Semester;
import Entity.Course;
import Entity.Faculties;
import Entity.Programme;

/**
 *
 * @author lynxs
 */
public class CourseManagementSubsystem {
    public static ListInterface<Programme> programList = ProgramList.getProgramList();
    public static ListInterface<Faculties> facultyList = FacultyList.getFacultyList();
    public static ListInterface<Course> courseList = CourseList.getCourseList();
    public static StackInterface<String> progressbar = new Stack<>();

    //courseList = courseList;
    private final Semester s202407 = new Semester(14, "01/07/2024");

    public CourseManagementSubsystem() {
    }
    

//==================== Course ================================//
    public boolean modifyCourse() {
        progressbar.push("Modify Course");

        int selection;
        boolean exit = false;
        while (!exit) {
            selection = menuIO.modifyCourse();
            if (selection == 0) {
                exit = true;
            } else {
                int course;
                switch (selection) {
                    case 1 -> {
                        progressbar.push("Add Program To course");
                        course = menuIO.selectCourse();
                        if (course != -1) {
                            addProgramToCourse(courseList.getElement(course));
                        }
                    }
                    case 2 -> {
                        progressbar.push("Remove Program from course");
                        course = menuIO.selectCourse();
                        if (course != -1) {
                            removeProgramFromCourse(courseList.getElement(course));
                        }
                    }
                    case 3 -> {
                        progressbar.push("Amend Course Detail in a Program");
                        int program = menuIO.selectProgram("Modify");
                        if(program != -1){
                            Programme p = programList.getElement(program);
                            amendCourseDetail(p);
                        }
                    }
                }
                progressbar.pop();
            }
        }
        progressbar.pop();
        return true;
    }  //[1]

    public boolean modifyCourse(Course c) {
        progressbar.push("Modify Course");
        int selection;
        do {
            selection = menuIO.modifyCourse();
            switch (selection) {
                case 1 -> {
                    progressbar.push("Add Program To course");
                    addProgramToCourse(c);
                }
                case 2 -> {
                    progressbar.push("Remove Program from course");
                    removeProgramFromCourse(c);
                }
                case 0 -> {

                }
            }
            progressbar.pop();
        } while (selection != 0);
        progressbar.pop();
        return true;
    }

    public static boolean addProgramToCourse(Course c) {
        boolean exit = false, add = true;
        //3 add program
        while (!exit) {
            messageAnd_IO_UI.courseDetail(c);
            int programI = menuIO.selectProgram("Add");  //display avaliable program
            if (programI != -1) {
                //read involved programm in course and make space for new
                String[] newInvolved = new String[c.getAddedProgram() + 1];
                for (int i = 0; i < c.getInvolvedProgramme().length; i++) {
                    newInvolved[i] = c.getInvolvedProgramme()[i];
                }
                //check if need to add the element check all the element with given program name
                add = true;
                for (int i = 0; i < newInvolved.length && add == true; i++) {
                    if (newInvolved[i] != null) {
                        if (newInvolved[i].compareTo(programList.getElement(programI).getProgrammeName()) == 0) {
                            add = false;
                        } else {
                            add = true;
                        }
                    }
                }
                if (add) {
                    newInvolved[c.getAddedProgram()] = programList.getElement(programI).getProgrammeName();

                    String[] programi = new String[programList.getElement(programI).getAddedCourse() + 1];
                    for (int i = 0; i < programList.getElement(programI).getInvolvedCourse().length; i++) {
                        programi[i] = programList.getElement(programI).getInvolvedCourse()[i];
                    }
                    programi[programList.getElement(programI).getAddedCourse()] = c.getCourseName();

                    //add relevant program name
                    c.setInvolvedProgramme(newInvolved);
                    programList.getElement(programI).setInvolvedCourse(programi);

                    messageAnd_IO_UI.programAdded();
                } else {
                    messageAnd_IO_UI.programExisted();
                }
                //return true;
            } else {
                int addProgramOrExit = menuIO.avaliableProgram();
                if (addProgramOrExit == 0) {
                    progressbar.push("Create New Program");
                    Programme p = messageAnd_IO_UI.createNewProgram();
                    
                    programList.add(p);
                    
                    messageAnd_IO_UI.programCreated();
                    progressbar.pop();
                } else if (addProgramOrExit == -1) {
                    exit = true;
                }
            }
        }
        return true;
    }

    public static boolean removeProgramFromCourse(Course c) {
        //check avaliability ? null ::= false : remove programme

        boolean exit = false;

        //3 remove program
        while (!exit) {
            int programRemove = menuIO.selectProgramInCourse(c);  //display avaliable program
            String[] s = new String[c.getAddedProgram() - 1];
            if (programRemove != -1) {
                Programme p = programList.getElement(programRemove);
                int j = 0;
                for (int i = 0; i < c.getInvolvedProgramme().length; i++) {
                    if (i != programRemove) {
                        s[j] = c.getInvolvedProgramme()[i];
                        j++;
                    }
                }

                int index = 0;
                for (int i = 0; i < p.getAddedCourse(); i++) {
                    if (p.getInvolvedCourse()[i].compareTo(c.getCourseName()) == 0) {
                        index = i;
                        break;
                    }
                    else{
                        index = -1;
                    }
                }
                if(index != -1){
                    for (int i = index; i < p.getAddedCourse() - 1; i++) {
                        if (p.getAddedCourse() > 1) {
                            p.getInvolvedCourse()[i] = p.getInvolvedCourse()[i + 1];
                        } else {
                            p.getInvolvedCourse()[i] = null;
                        }
                    }

                    c.setInvolvedProgramme(s);
                    messageAnd_IO_UI.programRemoved();
                }
            } else {
                exit = true;
            }
        }
        return true;
    }
    
//==================== Program ===============================//
    
    public boolean modifyProgram() {
        progressbar.push("Modify Program");
        
        int selection = 1;
        boolean exit  = false;
        while (selection != 0) {
            selection = menuIO.modifyProgram();
            if(selection == 0){
                exit = true;
            }else{
                int program;
                switch (selection) {
                    case 1 -> {
                        progressbar.push("Add New Course To Program");
                        program = menuIO.selectProgram("Modify");
                        if(program != -1){
                            Programme p = programList.getElement(program);
                            addNewCourseToProgramme(p);
                        }
                    }
                    case 2->{
                        progressbar.push("Add Existing Course to Program");
                        program = menuIO.selectProgram("Modify");
                        if(program != -1){
                            Programme p = programList.getElement(program);
                            addExistingCourseToProgramme(p);
                        }
                    }
                    case 3 -> {
                        progressbar.push("Remove Course From Program");
                        program = menuIO.selectProgram("Modify");
                        if(program != -1){
                            Programme p = programList.getElement(program);
                            removeCourseFromProgramme(p);
                        }
                    }
                }
                progressbar.pop();
            }
        }
        progressbar.pop();
        return true;
    }

    public boolean addNewCourseToProgramme(Programme p) {
        //enter course detail |-> check reputation/prevent redundant
        boolean exist = false;
        int index = 0;

        Course c = messageAnd_IO_UI.createNewCourse();
        
        if(c != null){
            //check if the course is repeated
            for (int i = 0; i < courseList.getLength(); i++) {
                if (courseList.getElement(i).getCourseCode().equals(c.getCourseCode())) {
                    messageAnd_IO_UI.courseExisted();
                    exist = true;
                    index = i;
                    break;
                }
            }
            if(exist){
                messageAnd_IO_UI.courseExisted();
            }else{
                //add into programm
                boolean add = menuIO.addCourseToProgram();
                if (add) {
                    String[] s = new String[p.getAddedCourse() + 1];
                    for(int i = 0; i < p.getAddedCourse(); i++){
                        s[i] = p.getInvolvedCourse()[i];
                    }
                    
                    s[p.getAddedCourse()] = c.getCourseName();
                    
                    p.setInvolvedCourse(s);
                    
                    
                    String[] s2 = new String[c.getAddedProgram() + 1];
                    s2[c.getAddedProgram()] = p.getProgrammeName();
                    
                    c.setInvolvedProgramme(s2);
                    
                    courseList.add(c);
                    messageAnd_IO_UI.courseAdded();
                }
            }
        }else{
            messageAnd_IO_UI.printMessage("Course detail is insufficient.");
            messageAnd_IO_UI.createFail();
        }
        return true;
    }

    public boolean addExistingCourseToProgramme(Programme p){
        boolean exit = false;
        while(!exit){
            int selectCourse = menuIO.selectCourse();
            if(selectCourse != -1){
                Course c = courseList.getElement(selectCourse);
                boolean add = menuIO.addCourseToProgram();
                if (add) {
                    String[] s = new String[p.getAddedCourse() + 1];
                    for(int i = 0; i < p.getAddedCourse(); i++){
                        s[i] = p.getInvolvedCourse()[i];
                    }
                    
                    s[p.getAddedCourse()] = c.getCourseName();
                    
                    p.setInvolvedCourse(s);
                    
                    String[] s2 = new String[c.getAddedProgram() + 1];
                    s2[c.getAddedProgram()] = p.getProgrammeName();
                    
                    c.setInvolvedProgramme(s2);
                    
                    courseList.add(c);
                    messageAnd_IO_UI.courseAdded();
                }
            }
        }
        return true;
    }
    
    public boolean removeCourseFromProgramme(Programme p) {
        //check avaliability in specified program ? null ::= false : removeCourse from the programList
        boolean exit = false;
        while (!exit) {
            int courseRemove = menuIO.selectCourseInProgram(p);

            String[] s = new String[p.getAddedCourse() - 1];
            if (courseRemove != -1) {
                Course c = courseList.getElement(courseRemove);
                int j = 0;
                for (int i = 0; i < p.getInvolvedCourse().length; i++) {
                    if(i != courseRemove){
                        s[j] = p.getInvolvedCourse()[i];
                        j++;
                    }
                }

                int indexc = 0;
                for (int i = 0; i < c.getAddedProgram(); i++) {
                    if(c.getInvolvedProgramme()[i].compareTo(p.getProgrammeName()) == 0){
                        indexc = i;
                        break;
                    }else{
                        indexc = -1;
                    }
                }
                if(indexc != -1){
                    for (int i = indexc; i < c.getAddedProgram() - 1; i++) {
                        if(p.getAddedCourse() > 1){
                            c.getInvolvedProgramme()[i] = c.getInvolvedProgramme()[i + 1];
                        }else{
                            c.getInvolvedProgramme()[i] = null;
                        }
                    }
                    p.setInvolvedCourse(s);
                    messageAnd_IO_UI.courseRemoved();
                }
            } else {
                exit = true;
            }
        }
        return true;
    }
    
    public void amendCourseDetail(Programme p) {
        int selection;
        ListInterface<Course> filter = new List<>();
        for (int i = 0; i < p.getInvolvedCourse().length; i++) {
            String s = p.getInvolvedCourse()[i];
            Course cs = courseList.find((Course c) -> s.compareTo(c.getCourseName()) == 0);
            if(cs != null){
                filter.add(cs);
            }
        }
        if(filter != null){
            selection = menuIO.selectCourse(filter);
            
            if (selection != -1) {
                messageAnd_IO_UI.modifyCourse(filter.getElement(selection));
                messageAnd_IO_UI.successfully("Amend");
            }else{
                messageAnd_IO_UI.amendFail();
            }
        }else{
            messageAnd_IO_UI.notFound("Course");
        }
    }
    
//===================== Search Course in Semester ====================//

    public void searchCourseInSemester() {
        progressbar.push("Search Course In Semester");
        Course searchC;
        //enter keyword
        String keyWord = menuIO.keyWordSearch(s202407.getSemCode(), "Course");
        if (keyWord.charAt(0) != '0') {
            ListInterface<Course> searchedList = courseList.filter((Course c) -> c.getCourseName().contains(keyWord) || c.getCourseCode().contains(keyWord));

            //show the relavant course
            if (!searchedList.isEmpty()) {
                int selection = menuIO.selectCourse(searchedList);
                if (selection != -1) {
                    searchC = courseList.getElement(selection);

                    //determine to modify or view detail
                    selection = menuIO.modifyViewCourse(searchC);
                    switch (selection) {
                        case 1 -> {
                            modifyCourse(searchC);
                        }
                        case 2 -> {
                            messageAnd_IO_UI.courseDetail(searchC);
                        }
                    }
                }
            } else {
                messageAnd_IO_UI.notFound("Course");
            }
        }
        progressbar.pop();
    }

    public static Course addFacultyToCourse(Course c) {
        progressbar.push("Add Faculty to Course");
        int selection = menuIO.selectFaculty();
        if(selection != -1){
            String[] s = new String[c.getJoinedFac() + 1];
            s[c.getJoinedFac()] = facultyList.getElement(selection).getFacName();
            c.setFaculties(s);

            s = new String[facultyList.getElement(selection).getInvolvedCourses() + 1];
            s[facultyList.getElement(selection).getInvolvedCourses()] = c.getCourseName();
            facultyList.getElement(selection).setAvaliableCourses(s);
        }
        progressbar.pop();
        return c;
    }

    public void listCourseFaculty() {
        progressbar.push("List Detail");
        int selection = menuIO.selectCourseFaculty();
        switch (selection) {
            case 1 -> { //select course to display faculties
                menuIO.courseInvolveFac();

            }
            case 2 -> {  //select faculties to display courses
                menuIO.facultyInvolveCou();

            }
        }
        progressbar.pop();
    }

    public void listCourseProgram() {
        //select course to display program
        progressbar.push("Program in a course");

        int selection = menuIO.selectCourse();
        if (selection != -1) {
            menuIO.courseInvolvedProgram(courseList.getElement(selection));
        }
        progressbar.pop();
    }

    public void genSummaryReport() {
        progressbar.push("Generate Report");
        int select = menuIO.generateReport();
        if(select != 0){
            switch(select){
                case 1 ->{
                    menuIO.generateReport1(s202407);
                }
                case 2 ->{
                    menuIO.generateReport2(s202407);
                }
            }
        }
        progressbar.pop();
    }

    public void start() {
        progressbar.push("Course Management");
        boolean exit = false;
        while (!exit) {
            int choseSubsystem = menuIO.menuPage();
            switch (choseSubsystem) {
                case 1 -> {
                    modifyCourse();
                }
                case 2 -> {
                    modifyProgram();
                }
                case 3 -> {
                    searchCourseInSemester();
                }
                case 4 -> {
                    listCourseFaculty();
                }
                case 5 -> {
                    listCourseProgram();
                }
                case 6 -> {
                    genSummaryReport();
                }
                case 0 -> {
                    exit = true;
                }
            }
            progressbar.pop();
        }
    }
}
