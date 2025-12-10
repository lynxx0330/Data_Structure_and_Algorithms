package Control;

import ADT.List;
import ADT.ListInterface;
import Boundary.StudentManagementUI;
import DAO.CentralDAO;
import Entity.Course;
import Entity.Student;
import Utility.MessageUI;

/**
 *
 * @author Justin Chan Lok Hang 
 */
public class StudentManagement {
    private final Central central = Central.getInstance();
    private final StudentManagementUI studentManagementUI = new StudentManagementUI();

    public void runStudentManagement() {
        int choice;

        do {
            choice = studentManagementUI.getMenuChoice();
            switch (choice) {
                case 0 ->
                    MessageUI.displayExitMessage();
                case 1 -> {
                    addNewStudent();
                    studentManagementUI.pressAnyKeyToContinue();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 2 -> {
                    studentManagementUI.listAllStudents(this.getAllStudents());
                    studentManagementUI.pressAnyKeyToContinue();
                }
                case 3 -> {
                    removeStudent();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 4 -> {
                    changeStudentDetails();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 5 -> {
                    seeTheCoursesAParticularStudentRegisteredFor();
                    studentManagementUI.pressAnyKeyToContinue();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 6 -> {
                    searchStudentForRegisteredCourses();
                    studentManagementUI.pressAnyKeyToContinue();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 7 -> {
                    removeStudentFromACourse();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 8 -> {
                    filterStudentForCoursesBasedOnCriteria();
                    studentManagementUI.pressAnyKeyToContinue();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 9 -> {
                    generateSummaryReportOfNumberOfMainElectiveResitAndRepeatStudentsForEachCourse();
                    studentManagementUI.pressAnyKeyToContinue();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                case 10 -> {
                    generateSummaryReportOfCoursesBasedOnTheirPopularityInDescendingOrder();
                    studentManagementUI.pressAnyKeyToContinue();
                    studentManagementUI.listAllStudents(this.getAllStudents());
                }
                default -> {
                    MessageUI.displayInvalidChoiceMessage();
                    studentManagementUI.pressAnyKeyToContinue();
                }

            }
            CentralDAO.saveToFile(central);

        } while (choice != 0);
    }

    public void addStudentToCourses(Student student) {
        while (studentManagementUI.shouldContinueAddingStudentToCourses()) {
            studentManagementUI.listAllCourses(getAllCourses());
            String courseID = studentManagementUI.inputCourseCode();
            Course course = central.courses.find((Course c) -> c.getCourseCode().equals(courseID));
            if (course == null) {
                studentManagementUI.printCourseNotFoundErrorMessage();
            } else {
                String courseType = studentManagementUI.inputCourseType();
                switch (courseType) {
                    case "main" ->
                        course.mainStudents.add(student);
                    case "elective" ->
                        course.electiveStudents.add(student);
                    case "repeat" ->
                        course.repeatStudents.add(student);
                    case "resit" ->
                        course.resitStudents.add(student);
                    default ->
                        studentManagementUI.printInvalidCourseTypeErrorMessage();
                }
            }
        }
    }

    public boolean isStudentInDatabase(String id) {
        return central.students.find((Student s) -> s != null && s.getStudID().equals(id)) != null;
    }

    public void addNewStudent() {
        String name = studentManagementUI.inputStudentName();
        String id = studentManagementUI.inputStudentID();
        int age = studentManagementUI.inputStudentAge();
        double mass = studentManagementUI.inputStudentMass();
        double height = studentManagementUI.inputStudentHeight();

        Student student = new Student(name, id, age, mass, height);
        central.students.add(student);

        //The code below adds the student to at least 1 course.
        boolean isStudentInAtLeastOneCourse;
        do {
            addStudentToCourses(student);
            isStudentInAtLeastOneCourse = central.courses.find(
                    (Course x) -> x.getAllStudents().contains(student)) != null;
            if (!isStudentInAtLeastOneCourse) {
                studentManagementUI.printAStudentMustBeInAtLeastOneCourseErrorMessage();
            }
        } while (!isStudentInAtLeastOneCourse);

        studentManagementUI.printStudentBill(student);
        System.out.println();
    }

    public void searchStudentForRegisteredCourses() {
        studentManagementUI.listAllCourses(getAllCourses());
        String courseCode = studentManagementUI.inputCourseCode();
        ListInterface<Course> registeredCourses
                = central.courses.filter((Course c) -> c.getCourseCode().equals(courseCode));

        for (Course c : (List<Course>) registeredCourses) {
            studentManagementUI.printBorder();
            System.out.println("Students that are registered for " + c.getCourseName() + "(main)");
            for (Student s : (List<Student>) c.mainStudents) {
                System.out.println(s);
            }
            studentManagementUI.printBorder();
            System.out.println("\n\n");

            studentManagementUI.printBorder();
            System.out.println("Students that are registered for " + c.getCourseName() + "(elective)");
            for (Student s : (List<Student>) c.electiveStudents) {
                System.out.println(s);
            }
            studentManagementUI.printBorder();
            System.out.println("\n\n");

            studentManagementUI.printBorder();
            System.out.println("Students that are registered for " + c.getCourseName() + "(resit)");
            for (Student s : (List<Student>) c.resitStudents) {
                System.out.println(s);
            }
            studentManagementUI.printBorder();
            System.out.println("\n\n");

            studentManagementUI.printBorder();
            System.out.println("Students that are registered for " + c.getCourseName() + "(repeat)");
            for (Student s : (List<Student>) c.repeatStudents) {
                System.out.println(s);
            }
            studentManagementUI.printBorder();
            System.out.println("\n\n");
        }
    }

    public void removeStudentFromACourse() {
        studentManagementUI.listAllStudents(getAllStudents());
        String studentID = studentManagementUI.inputStudentID();

        Student student = Central.getInstance().students.find((Student s) -> s != null && s.getStudID().equals(studentID));
        if (student == null) {
            studentManagementUI.printStudentNotFoundErrorMessage();
            return;
        }

        this.seeTheCoursesAParticularStudentRegisteredFor(student);
        String courseID = studentManagementUI.inputCourseCode();
        String courseType = studentManagementUI.inputCourseType();

        Course courseWhereTheStudentWillBeRemovedFrom = central.courses.find(
                (Course course) -> course.getCourseCode().equals(courseID)
        );
        if (courseWhereTheStudentWillBeRemovedFrom == null) {
            studentManagementUI.printCourseNotFoundErrorMessage();
            return;
        }
        switch (courseType) {
            case "main" ->
                courseWhereTheStudentWillBeRemovedFrom.mainStudents.remove((Student s) -> s.getStudID().equals(studentID));
            case "elective" ->
                courseWhereTheStudentWillBeRemovedFrom.electiveStudents.remove((Student s) -> s.getStudID().equals(studentID));
            case "repeat" ->
                courseWhereTheStudentWillBeRemovedFrom.repeatStudents.remove((Student s) -> s.getStudID().equals(studentID));
            case "resit" ->
                courseWhereTheStudentWillBeRemovedFrom.resitStudents.remove((Student s) -> s.getStudID().equals(studentID));
            default ->
                studentManagementUI.printInvalidCourseTypeErrorMessage();
        }
    }

    public void filterStudentForCoursesBasedOnCriteria() {
        double minimumMass = studentManagementUI.inputMinimumMass();
        double maximumMass = studentManagementUI.inputMaximumMass();
        double minimumHeight = studentManagementUI.inputMinimumHeight();
        double maximumHeight = studentManagementUI.inputMaximumHeight();

        ListInterface<Student> studentsThatAreEligible = central.students.filter((Student student) -> (student.getMass() >= minimumMass && student.getMass() <= maximumMass
                && student.getHeight() >= minimumHeight && student.getHeight() <= maximumHeight)
        );

        studentManagementUI.printBorder();
        studentManagementUI.printTheTextListOfStudentsThatAreEligible();

        for (Student s : (List<Student>) studentsThatAreEligible) {
            System.out.println(s);
            System.out.println();
        }
        studentManagementUI.printBorder();
    }

    public void generateSummaryReportOfCoursesBasedOnTheirPopularityInDescendingOrder() {
        central.courses.sort((Course x, Course y) -> x.getAllStudents().getLength()
                >= y.getAllStudents().getLength());

        studentManagementUI.printBorder();
        studentManagementUI.printTheTextListOfCoursesBasedOnTheirPopularityInDescendingOrder();
        for (Course c : (List<Course>) central.courses) {
            System.out.print(c);
            System.out.println("Number of students registered: " + c.getAllStudents().getLength());
            System.out.println();
        }
        studentManagementUI.printBorder();
    }

    public void generateSummaryReportOfNumberOfMainElectiveResitAndRepeatStudentsForEachCourse() {

        studentManagementUI.printBorder();
        studentManagementUI.printTheTextNumberOfMainElectiveResitAndRepeatStudentsForEachCourse();
        System.out.println();
        for (Course c : (List<Course>) central.courses) {
            System.out.print(c);
            studentManagementUI.printNumberOfStudentsForEachCourseType(c);
            System.out.println();
        }
        studentManagementUI.printBorder();
    }

    public void removeStudent() {
        studentManagementUI.listAllStudents(getAllStudents());
        String idOfStudentToBeRemoved = studentManagementUI.inputStudentID();
        if (!isStudentInDatabase(idOfStudentToBeRemoved)) {
            studentManagementUI.printStudentNotFoundErrorMessage();
            return;
        }
        central.students.remove((Student student) -> student != null && student.getStudID().equals(idOfStudentToBeRemoved));
    }

    public void changeStudentDetails(String whatToChange) {
        studentManagementUI.listAllStudents(getAllStudents());
        String studentID = studentManagementUI.inputStudentID();
        Student studentToBeUpdated = central.students.find((Student student) -> student.getStudID().equals(studentID));
        if (studentToBeUpdated == null) {
            studentManagementUI.printStudentNotFoundErrorMessage();
            return;
        }

        switch (whatToChange) {
            case "mass" -> {
                double newStudentMass = studentManagementUI.inputNewStudentMass();
                studentToBeUpdated.setMass(newStudentMass);
            }
            case "height" -> {
                double newStudentHeight = studentManagementUI.inputNewStudentHeight();
                studentToBeUpdated.setHeight(newStudentHeight);
            }
            case "name" -> {
                String newStudentName = studentManagementUI.inputNewStudentName();
                studentToBeUpdated.setStudName(newStudentName);
            }
            case "age" -> {
                int newStudentAge = studentManagementUI.inputNewStudentAge();
                studentToBeUpdated.setAge(newStudentAge);
            }
            case "id" -> {
                String newStudentID = studentManagementUI.inputNewStudentID();
                studentToBeUpdated.setStudID(newStudentID);
            }

            default ->
                throw new IllegalArgumentException("Illegal value for the parameter whatToChange. " + ""
                        + "Allowed values are \"mass\" or \"height\" or \"name\" or \"age\" or \"id\". ");
        }

    }

    public void changeStudentDetails() {
        int choice = studentManagementUI.getMenuChoiceForChangeStudentDetails();

        switch (choice) {
            case 0 -> {
            }
            case 1 ->
                changeStudentDetails("id");
            case 2 ->
                changeStudentDetails("name");
            case 3 ->
                changeStudentDetails("age");
            case 4 ->
                changeStudentDetails("mass");
            case 5 ->
                changeStudentDetails("height");
            default -> {
                MessageUI.displayInvalidChoiceMessage();
                studentManagementUI.pressAnyKeyToContinue();
            }

        }
    }

    public String getAllStudents() {
        String outputStr = "";
        for (int i = 0; i < central.students.getLength(); i++) {
            outputStr += central.students.getElement(i) + "\n";
        }
        return outputStr;
    }

    public String getAllCourses() {
        String outputStr = "";
        for (int i = 0; i < central.courses.getLength(); i++) {
            outputStr += central.courses.getElement(i) + "\n";
        }
        return outputStr;
    }

    public void displayStudents() {
        studentManagementUI.listAllStudents(getAllStudents());
    }

    public void displayCourses() {
        studentManagementUI.listAllCourses(getAllCourses());
    }

    public void seeTheCoursesAParticularStudentRegisteredFor() {

        studentManagementUI.listAllStudents(getAllStudents());
        String id = studentManagementUI.inputStudentID();
        Student student = central.students.find((Student s) -> s.getStudID().equals(id));
        if (student == null) {
            studentManagementUI.printStudentNotFoundErrorMessage();
            return;
        }
        seeTheCoursesAParticularStudentRegisteredFor(student);
    }

    public void seeTheCoursesAParticularStudentRegisteredFor(Student student) {
        ListInterface<Course> mainCoursesThatTheStudentRegisteredFor
                = central.courses.filter((Course c) -> c.mainStudents.contains(student));

        ListInterface<Course> electiveCoursesThatTheStudentRegisteredFor
                = central.courses.filter((Course c) -> c.electiveStudents.contains(student));

        ListInterface<Course> resitCoursesThatTheStudentRegisteredFor
                = central.courses.filter((Course c) -> c.resitStudents.contains(student));

        ListInterface<Course> repeatCoursesThatTheStudentRegisteredFor
                = central.courses.filter((Course c) -> c.repeatStudents.contains(student));
        studentManagementUI.printBorder();

        System.out.println("List of Courses That Are Registered By This Student");
        for (Course c : (List<Course>) mainCoursesThatTheStudentRegisteredFor) {
            System.out.print(c);
            System.out.println("Course type: Main\n");
        }

        for (Course c : (List<Course>) electiveCoursesThatTheStudentRegisteredFor) {
            System.out.print(c);
            System.out.println("Course type: Elective\n");
        }

        for (Course c : (List<Course>) resitCoursesThatTheStudentRegisteredFor) {
            System.out.print(c);
            System.out.println("Course type: Resit\n");
        }

        for (Course c : (List<Course>) repeatCoursesThatTheStudentRegisteredFor) {
            System.out.print(c);
            System.out.println("Course type: Repeat\n");
        }

//       studentManagementUI.printBorder();
    }

    public static void start() {
        StudentManagement studentManagement = new StudentManagement();
        studentManagement.runStudentManagement();
    }
}
