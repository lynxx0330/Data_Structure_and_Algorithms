package Control;

import ADT.*;
import Boundary.menu;
import DAO.TutgroupList;
import DAO.StudentList;
import Entity.Student;
import Entity.TutorialGroup;
import Utility.Validation;
import java.util.Scanner;
import java.util.regex.*;

/**
 *
 * @author Eric
 */
public class TutorialGroupManagement {

    public static ListInterface<TutorialGroup> programeGroup = new TutgroupList().gettutgroupList();
    private static Scanner input = new Scanner(System.in);
    public static ListInterface<Student> Stud = new StudentList().getstudList();
    public static ListInterface<Student> Stud1 = new StudentList().getstud1List();
    public static ListInterface<Student> Stud2 = new StudentList().getstud2List();
    public static ListInterface<Student> Stud3 = new StudentList().getstud3List();
    public static ListInterface<Student> emp = new List<>();

    public void addTut() {
        String tutGroup;
        String regex = "^TutorialGroup\\s*\\d+$";
        Pattern pattern = Pattern.compile(regex);

        boolean valid = false;

        do {
            System.out.print("Please enter the Tutorial Group Name: ");
            tutGroup = input.nextLine();

            Matcher matcher = pattern.matcher(tutGroup);

            if (matcher.matches()) {
                valid = true;
            } else {
                System.out.println("Invalid format. Please enter a name in the format 'Tutorial Group <number>'.");
            }
        } while (!valid);

        System.out.print("Please enter the Tutorial Group Maximum Capacity: ");
        int maximumCap = input.nextInt();
        while (maximumCap <= 0) {
            System.out.print("Maximum capacity should be greater than 0. Please enter again: ");
            maximumCap = input.nextInt();
        }

        System.out.print("Please enter the Number of Students of Tutorial Group: ");
        int numStd = input.nextInt();
        while (numStd < 0 || numStd > maximumCap) {
            System.out.print("Number of students should be between 0 and maximum capacity. Please enter again: ");
            numStd = input.nextInt();
        }

        TutorialGroup tut = new TutorialGroup(tutGroup, maximumCap, numStd);
        tut.setCode(tutGroup);
        programeGroup.add(tut);

        System.out.println("Tutorial Added.");
    }

    public void removeTut() {
        displayTut();
        System.out.print("\nEnter the line number of the item to be removed: ");
        int lineNumber = input.nextInt();
        if (lineNumber > 0) {
            programeGroup.remove(lineNumber - 1);
        }
        switch (lineNumber) {
            case 1 -> {
                Stud.clear();
                for (int i = 0; i < Stud1.getLength(); i++) {
                    Stud.add(Stud1.getElement(i));
                }
                Stud1.clear();
                for (int i = 0; i < Stud2.getLength(); i++) {
                    Stud1.add(Stud2.getElement(i));
                }
                Stud2.clear();
                for (int i = 0; i < Stud3.getLength(); i++) {
                    Stud2.add(Stud3.getElement(i));
                }
                Stud3.clear();
            }
            case 2 -> {
                Stud1.clear();
                for (int i = 0; i < Stud2.getLength(); i++) {
                    Stud1.add(Stud2.getElement(i));
                }
                Stud2.clear();
                for (int i = 0; i < Stud3.getLength(); i++) {
                    Stud2.add(Stud3.getElement(i));
                }
                Stud3.clear();
            }
            case 3 -> {
                Stud2.clear();
                for (int i = 0; i < Stud3.getLength(); i++) {
                    Stud2.add(Stud3.getElement(i));
                }
                Stud3.clear();
            }
            case 4 ->
                Stud3.clear();
            default -> {
            }
        }
        System.out.println("Tutorial Removed.");
    }

    public void displayTut() {
        System.out.println("\nTutorial Group List");
        for (int i = 0; i < programeGroup.getLength(); i++) {
            System.out.printf("%3d. %s\n", (i + 1), programeGroup.getElement(i));
        }

    }

    public void displaySt(int choice) {  // for the display students list of the removeStd
        switch (choice) {
            case 0 -> {
                System.out.println(programeGroup.getElement(choice));
                for (int i = 0; i < Stud.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud.getElement(i).getStudName(), Stud.getElement(i).getStdid());
                }
            }
            case 1 -> {
                System.out.println(programeGroup.getElement(choice));
                for (int i = 0; i < Stud1.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud1.getElement(i).getStudName(), Stud1.getElement(i).getStdid());
                }
            }
            case 2 -> {
                System.out.println(programeGroup.getElement(choice));
                for (int i = 0; i < Stud2.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud2.getElement(i).getStudName(), Stud2.getElement(i).getStdid());
                }
            }
            case 3 -> {
                System.out.println(programeGroup.getElement(choice));
                for (int i = 0; i < Stud3.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud3.getElement(i).getStudName(), Stud3.getElement(i).getStdid());
                }
            }
            case 4 -> {
                System.out.println(programeGroup.getElement(choice));
                for (int i = 0; i < emp.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), emp.getElement(i).getStudName(), emp.getElement(i).getStdid());
                }
            }
            default -> {
            }
        }

    }

    public Student readInfo() {
        System.out.print("Please enter the Student Name: ");
        String stuname = input.nextLine();
        while (!Validation.isValidName(stuname)) {
            System.out.print("Invalid name. Please enter again: ");
            stuname = input.nextLine();
        }
        System.out.print("Please enter the Student ID: ");
        String id = Validation.validateStudentID(); // Use next() for reading a single word

        System.out.print("Please enter the Student Age: ");
        int age = input.nextInt();
        while (!Validation.isValidAge(age)) {
            System.out.print("Invalid age. Please enter again: ");
            age = input.nextInt();
        }
        System.out.print("Please enter the Student weight: ");
        double weight = input.nextDouble();
        while (!Validation.isValidWeight((int) weight)) {
            System.out.print("Invalid weight. Please enter again: ");
            weight = input.nextDouble();
        }
        System.out.print("Please enter the Student height: ");
        double height = input.nextDouble();
        while (!Validation.isValidHeight((int) height)) {
            System.out.print("Invalid height. Please enter again: ");
            height = input.nextDouble();
        }
        Student s = new Student(stuname, id, age, weight, height);
        return s;
    }

    public void addStd() {
        displayTut();
        System.out.print("\nPlease enter the tutorial group that you want adding student:");
        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {
            case 1 -> {  // add in to the first choice

                Student std = readInfo();
                Stud.add(std);
                programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() + 1);
            }
            case 2 -> { //add to the second choice

                Student std1 = readInfo();
                Stud1.add(std1);
                programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() + 1);
            }
            case 3 -> {//add to the third choice
                Student std2 = readInfo();
                Stud2.add(std2);
                programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() + 1);
            }
            case 4 -> {//add to the fourth choice

                Student std3 = readInfo();
                Stud3.add(std3);
                programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() + 1);
            }
            case 5 -> {//add to the fifth choice
                Student std4 = readInfo();
                emp.add(std4);
                programeGroup.getElement(4).setNumStd(programeGroup.getElement(4).getNumStd() + 1);
            }
            default -> {
                System.out.println(Validation.inValidChoice());
            }
        }
        if (choice != 0) {
            System.out.println("Student Added.");
        }
    }

    public void removeStd() {
        displayTut();
        System.out.print("\nPlease enter the tutorial group that you want remove student:");
        int choice = input.nextInt();
        input.nextLine();
        switch (choice) {
            case 1 -> {
                displaySt(choice - 1);
                System.out.print("\nEnter the line number of the Student to be removed: ");
                int lineNumber = input.nextInt();
                Stud.remove(lineNumber - 1);
                programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() - 1);
            }
            case 2 -> {
                displaySt(choice - 1);
                System.out.print("\nEnter the line number of the Student to be removed: ");
                int lineNumber = input.nextInt();
                Stud1.remove(lineNumber - 1);
                programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() - 1);
            }
            case 3 -> {
                displaySt(choice - 1);
                System.out.print("\nEnter the line number of the Student to be removed: ");
                int lineNumber = input.nextInt();
                Stud2.remove(lineNumber - 1);
                programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() - 1);
            }
            case 4 -> {
                displaySt(choice - 1);
                System.out.print("\nEnter the line number of the Student to be removed: ");
                int lineNumber = input.nextInt();
                Stud3.remove(lineNumber - 1);
                programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() - 1);
            }
            case 5 -> {
                displaySt(choice - 1);
                System.out.print("\nEnter the line number of the Student to be removed: ");
                int lineNumber = input.nextInt();
                emp.remove(lineNumber - 1);
                programeGroup.getElement(4).setNumStd(programeGroup.getElement(4).getNumStd() - 1);
            }
            default -> {
                System.out.println(Validation.inValidChoice());
            }
        }
        if (choice != 0) {
            System.out.println("Student Removed.");
        }
    }

    public void displayStd(){
        displayTut();
        System.out.print("\nPlease enter the tutorial group that you want display student:");
        int choice = input.nextInt();
        switch (choice) {
            case 1 -> {
                System.out.println(programeGroup.getElement(choice - 1));
                for (int i = 0; i < Stud.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud.getElement(i).getStudName(), Stud.getElement(i).getStdid());
                }
            }
            case 2 -> {
                System.out.println(programeGroup.getElement(choice - 1));
                for (int i = 0; i < Stud1.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud1.getElement(i).getStudName(), Stud1.getElement(i).getStdid());
                }
            }
            case 3 -> {
                System.out.println(programeGroup.getElement(choice - 1));
                for (int i = 0; i < Stud2.getLength(); i++) {
                   System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud2.getElement(i).getStudName(), Stud2.getElement(i).getStdid());
                }
            }
            case 4 -> {
                System.out.println(programeGroup.getElement(choice - 1));
                for (int i = 0; i < Stud3.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), Stud3.getElement(i).getStudName(), Stud3.getElement(i).getStdid());
                }
            }
            case 5 -> {
                System.out.println(programeGroup.getElement(choice - 1));
                for (int i = 0; i < emp.getLength(); i++) {
                    System.out.printf("%3d. %-24s %20s\n", (i + 1), emp.getElement(i).getStudName(), emp.getElement(i).getStdid());
                }
            }
            case 0 -> {              
            }
            default -> {
                System.out.println(Validation.inValidChoice());
            }
        }
    }
    
    public void changeGrp() {
        displayTut();
        System.out.print("\nPlease enter the Tutorial Group that exist the student you want to change:");
        int choice = input.nextInt();
        switch (choice) {
            case 1 -> {
                displaySt(choice - 1);
                System.out.print("\nPlease enter the student you want to change Group:");
                int lineNumber = input.nextInt();
                displayTut();
                System.out.print("\nPlease enter the Tutorial Group you want to change: ");
                int no = input.nextInt();
                switch (no) {
                    case 1 -> {
                        Validation.failchange();
                    }
                    case 2 -> {
                        Stud1.add(Stud.getElement(lineNumber - 1));
                        Stud.remove(lineNumber - 1);
                        programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() + 1);
                        programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() - 1);
                    }
                    case 3 -> {
                        Stud2.add(Stud.getElement(lineNumber - 1));
                        Stud.remove(lineNumber - 1);
                        programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() + 1);
                        programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() - 1);
                    }
                    case 4 -> {
                        Stud3.add(Stud.getElement(lineNumber - 1));
                        Stud.remove(lineNumber - 1);
                        programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() + 1);
                        programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() - 1);
                    }
                    default -> {
                        System.out.print(Validation.inValidNo());
                    }
                }
                if (no != 1 && no != 0) {
                    System.out.println("Successful Change");
                }
            }
            case 2 -> {
                displaySt(choice - 1);
                System.out.print("\nPlease enter the student you want to change Group:");
                int lineNumber = input.nextInt();
                displayTut();
                System.out.print("\nPlease enter the Tutorial Group you want to change");
                int no = input.nextInt();
                switch (no) {
                    case 1 -> {
                        Stud.add(Stud1.getElement(lineNumber - 1));
                        Stud1.remove(lineNumber - 1);
                        programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() + 1);
                        programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() - 1);
                    }
                    case 2 -> {
                        Validation.failchange();
                    }
                    case 3 -> {
                        Stud2.add(Stud1.getElement(lineNumber - 1));
                        Stud1.remove(lineNumber - 1);
                        programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() + 1);
                        programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() - 1);
                    }
                    case 4 -> {
                        Stud3.add(Stud1.getElement(lineNumber - 1));
                        Stud1.remove(lineNumber - 1);
                        programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() + 1);
                        programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() - 1);
                    }
                    default -> {
                        System.out.print(Validation.inValidNo());
                    }
                }
                if (no != 1 && no != 0) {
                    System.out.println("Successful Change");
                }
                //validation
            }
            case 3 -> {
                displaySt(choice - 1);
                System.out.print("\nPlease enter the student you want to change Group:");
                int lineNumber = input.nextInt();
                displayTut();
                System.out.print("\nPlease enter the Tutorial Group you want to change");
                int no = input.nextInt();
                switch (no) {
                    case 1 -> {
                        Stud.add(Stud2.getElement(lineNumber - 1));
                        Stud2.remove(lineNumber - 1);
                        programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() + 1);
                        programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() - 1);
                    }
                    case 2 -> {
                        Stud1.add(Stud2.getElement(lineNumber - 1));
                        Stud2.remove(lineNumber - 1);
                        programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() + 1);
                        programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() - 1);
                    }
                    case 3 -> {
                        Validation.failchange();
                    }
                    case 4 -> {
                        Stud3.add(Stud2.getElement(lineNumber - 1));
                        Stud2.remove(lineNumber - 1);
                        programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() + 1);
                        programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() - 1);
                    }
                    default -> {
                        System.out.print(Validation.inValidNo());
                    }
                }
                if (no != 1 && no != 0) {
                    System.out.println("Successful Change");
                }
                //validation
            }
            case 4 -> {
                displaySt(choice - 1);
                System.out.print("\nPlease enter the student you want to change Group:");
                int lineNumber = input.nextInt();
                displayTut();
                System.out.print("\nPlease enter the Tutorial Group you want to change");
                int no = input.nextInt();
                switch (no) {
                    case 1 -> {
                        Stud.add(Stud3.getElement(lineNumber - 1));
                        Stud3.remove(lineNumber - 1);
                        programeGroup.getElement(0).setNumStd(programeGroup.getElement(0).getNumStd() + 1);
                        programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() - 1);
                    }
                    case 2 -> {
                        Stud1.add(Stud3.getElement(lineNumber - 1));
                        Stud3.remove(lineNumber - 1);
                        programeGroup.getElement(1).setNumStd(programeGroup.getElement(1).getNumStd() + 1);
                        programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() - 1);
                    }
                    case 3 -> {
                        Stud2.add(Stud3.getElement(lineNumber - 1));
                        Stud3.remove(lineNumber - 1);
                        programeGroup.getElement(2).setNumStd(programeGroup.getElement(2).getNumStd() + 1);
                        programeGroup.getElement(3).setNumStd(programeGroup.getElement(3).getNumStd() - 1);
                    }
                    case 4 -> {
                        Validation.failchange();
                    }
                    default -> {
                        System.out.print(Validation.inValidNo());
                    }
                }
                if (no != 1 && no != 0) {
                    System.out.println("Successful Change");
                }
                //validation
            }
            case 0 -> {
            }
            default -> {
                System.out.print(Validation.inValidChoice());
            }
        }
    }

    public void combinegrp() {
        int choice;
        do {
            choice = menu.combine();

            switch (choice) {
                case 1 -> {
                    int selection;
                    do {
                        selection = menu.criteria();
                        switch (selection) {
                            case 1 -> {

                                int selection1;
                                do {
                                    selection1 = menu.less15();
                                    switch (selection1) {
                                        case 1 -> {
                                            for (int i = 0; i < Stud.getLength(); i++) {
                                                emp.add(Stud.getElement(i));
                                            }
                                            Stud.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 2 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 1 and 2");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(0).getNumStd() + programeGroup.getElement(1).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud1.getLength(); i++) {
                                                            emp.add(Stud1.getElement(i));
                                                        }
                                                        Stud1.clear();
                                                        menu();

                                                    }
                                                    case 3 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 1 and 3");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(0).getNumStd() + programeGroup.getElement(2).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud2.getLength(); i++) {
                                                            emp.add(Stud2.getElement(i));
                                                        }
                                                        Stud2.clear();
                                                        menu();
                                                    }
                                                    case 4 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 1 and 4");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(0).getNumStd() + programeGroup.getElement(3).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud3.getLength(); i++) {
                                                            emp.add(Stud3.getElement(i));
                                                        }
                                                        Stud3.clear();
                                                        menu();
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 1) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);

                                        }
                                        case 2 -> {
                                            for (int i = 0; i < Stud1.getLength(); i++) {
                                                emp.add(Stud1.getElement(i));
                                            }
                                            Stud1.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 2 and 1");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(1).getNumStd() + programeGroup.getElement(0).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud.getLength(); i++) {
                                                            emp.add(Stud.getElement(i));
                                                        }
                                                        Stud.clear();
                                                        menu();
                                                    }
                                                    case 2 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 3 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 2 and 3");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(1).getNumStd() + programeGroup.getElement(2).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud2.getLength(); i++) {
                                                            emp.add(Stud2.getElement(i));
                                                        }
                                                        Stud2.clear();
                                                        menu();
                                                    }
                                                    case 4 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 2 and 4");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(1).getNumStd() + programeGroup.getElement(3).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud3.getLength(); i++) {
                                                            emp.add(Stud3.getElement(i));
                                                        }
                                                        Stud3.clear();
                                                        menu();
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud1.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 2) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);

                                        }
                                        case 3 -> {
                                            for (int i = 0; i < Stud2.getLength(); i++) {
                                                emp.add(Stud2.getElement(i));
                                            }
                                            Stud2.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 3 and 1");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(2).getNumStd() + programeGroup.getElement(0).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud.getLength(); i++) {
                                                            emp.add(Stud.getElement(i));
                                                        }
                                                        Stud.clear();
                                                        menu();
                                                    }
                                                    case 2 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 3 and 2");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(2).getNumStd() + programeGroup.getElement(1).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud1.getLength(); i++) {
                                                            emp.add(Stud1.getElement(i));
                                                        }
                                                        Stud1.clear();
                                                        menu();
                                                    }
                                                    case 3 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 4 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 3 and 4");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(2).getNumStd() + programeGroup.getElement(3).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud3.getLength(); i++) {
                                                            emp.add(Stud3.getElement(i));
                                                        }
                                                        Stud3.clear();
                                                        menu();
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud2.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 3) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);

                                        }
                                        case 4 -> {
                                            for (int i = 0; i < Stud3.getLength(); i++) {
                                                emp.add(Stud3.getElement(i));
                                            }
                                            Stud3.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 4 and 1");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(3).getNumStd() + programeGroup.getElement(0).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud.getLength(); i++) {
                                                            emp.add(Stud.getElement(i));
                                                        }
                                                        Stud.clear();
                                                        menu();
                                                    }
                                                    case 2 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 4 and 2");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(3).getNumStd() + programeGroup.getElement(1).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud1.getLength(); i++) {
                                                            emp.add(Stud1.getElement(i));
                                                        }
                                                        Stud1.clear();
                                                        menu();
                                                    }
                                                    case 3 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 4 and 3");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(3).getNumStd() + programeGroup.getElement(2).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud2.getLength(); i++) {
                                                            emp.add(Stud2.getElement(i));
                                                        }
                                                        Stud2.clear();
                                                        menu();
                                                    }
                                                    case 4 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud3.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 4) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);

                                        }
                                        case 0 -> {
                                        }
                                        default -> {
                                            System.out.print(Validation.inValidSelection());
                                        }
                                    }
                                } while (selection1 != 0);
                            }
                            case 2 -> {

                                int selection1;
                                do {
                                    selection1 = menu.more15();
                                    switch (selection1) {
                                        case 1 -> {
                                            for (int i = 0; i < Stud.getLength(); i++) {
                                                emp.add(Stud.getElement(i));
                                            }
                                            Stud.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 2 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 1 and 2");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(0).getNumStd() + programeGroup.getElement(1).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud1.getLength(); i++) {
                                                            emp.add(Stud1.getElement(i));
                                                        }
                                                        Stud1.clear();
                                                        menu();

                                                    }
                                                    case 3 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 1 and 3");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(0).getNumStd() + programeGroup.getElement(2).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud2.getLength(); i++) {
                                                            emp.add(Stud2.getElement(i));
                                                        }
                                                        Stud2.clear();
                                                        menu();
                                                    }
                                                    case 4 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 1 and 4");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(0).getNumStd() + programeGroup.getElement(3).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud3.getLength(); i++) {
                                                            emp.add(Stud3.getElement(i));
                                                        }
                                                        Stud3.clear();
                                                        menu();
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 1) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);
                                        }
                                        case 2 -> {
                                            for (int i = 0; i < Stud1.getLength(); i++) {
                                                emp.add(Stud1.getElement(i));
                                            }
                                            Stud1.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 2 and 1");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(1).getNumStd() + programeGroup.getElement(0).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud.getLength(); i++) {
                                                            emp.add(Stud.getElement(i));
                                                        }
                                                        Stud.clear();
                                                        menu();
                                                    }
                                                    case 2 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 3 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 2 and 3");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(1).getNumStd() + programeGroup.getElement(2).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud2.getLength(); i++) {
                                                            emp.add(Stud2.getElement(i));
                                                        }
                                                        Stud2.clear();
                                                        menu();
                                                    }
                                                    case 4 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 2 and 4");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(1).getNumStd() + programeGroup.getElement(3).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud3.getLength(); i++) {
                                                            emp.add(Stud3.getElement(i));
                                                        }
                                                        Stud3.clear();
                                                        menu();
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud1.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 2) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);

                                        }
                                        case 3 -> {
                                            for (int i = 0; i < Stud2.getLength(); i++) {
                                                emp.add(Stud2.getElement(i));
                                            }
                                            Stud2.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 3 and 1");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(2).getNumStd() + programeGroup.getElement(0).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud.getLength(); i++) {
                                                            emp.add(Stud.getElement(i));
                                                        }
                                                        Stud.clear();
                                                        menu();
                                                    }
                                                    case 2 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 3 and 2");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(2).getNumStd() + programeGroup.getElement(1).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud1.getLength(); i++) {
                                                            emp.add(Stud1.getElement(i));
                                                        }
                                                        Stud1.clear();
                                                        menu();
                                                    }
                                                    case 3 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 4 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 3 and 4");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(2).getNumStd() + programeGroup.getElement(3).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud3.getLength(); i++) {
                                                            emp.add(Stud3.getElement(i));
                                                        }
                                                        Stud3.clear();
                                                        menu();
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud2.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 3) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);

                                        }
                                        case 4 -> {
                                            for (int i = 0; i < Stud3.getLength(); i++) {
                                                emp.add(Stud3.getElement(i));
                                            }
                                            Stud3.clear();
                                            int selection2;
                                            do {
                                                selection2 = menu.less();
                                                switch (selection2) {
                                                    case 1 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 4 and 1");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(3).getNumStd() + programeGroup.getElement(0).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud.getLength(); i++) {
                                                            emp.add(Stud.getElement(i));
                                                        }
                                                        Stud.clear();
                                                        menu();
                                                    }
                                                    case 2 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 4 and 2");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(3).getNumStd() + programeGroup.getElement(1).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud1.getLength(); i++) {
                                                            emp.add(Stud1.getElement(i));
                                                        }
                                                        Stud1.clear();
                                                        menu();
                                                    }
                                                    case 3 -> {
                                                        TutorialGroup tut = new TutorialGroup();
                                                        tut.setCode("TutorialGroup 4 and 3");
                                                        tut.setmaximumcap(40);
                                                        tut.setNumStd(programeGroup.getElement(3).getNumStd() + programeGroup.getElement(2).getNumStd());
                                                        programeGroup.add(tut);
                                                        for (int i = 0; i < Stud2.getLength(); i++) {
                                                            emp.add(Stud2.getElement(i));
                                                        }
                                                        Stud2.clear();
                                                        menu();
                                                    }
                                                    case 4 -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                    case 0 -> {
                                                        for (int i = 0; i < emp.getLength(); i++) {
                                                            Stud3.add(emp.getElement(i));
                                                        }
                                                        emp.clear();
                                                    }
                                                    default -> {
                                                        System.out.print(Validation.inValidSelection());
                                                    }
                                                }
                                                if (selection2 != 0 && selection2 != 4) {
                                                    System.out.println("Successful Combine");
                                                }

                                            } while (selection2 != 0);

                                        }
                                        case 0 -> {
                                        }
                                        default -> {
                                            System.out.print(Validation.inValidSelection());
                                        }
                                    }
                                } while (selection1 != 0);
                            }
                            case 0 -> {
                            }
                            default ->
                                Validation.inValidCriteria();
                        }
                    } while (selection != 0);
                }
                case 0 -> {
                }
                default -> {
                    Validation.inValidCriteria();
                }
            }
        } while (choice != 0);
    }

    public static int generateReport() {
        System.out.println("*");
        System.out.println("*Generate Report                              *");
        System.out.println("*1. Total students in a programe              *");
        System.out.println("*2. Total tutorial group in a programe        *");
        System.out.println("*0. Back                                      *");
        System.out.println("*");
        System.out.print("Enter choice (1..2): ");
        int choice = input.nextInt();
        System.out.println("");
        return choice;
    }

    public void menu() {
        int choice;
        do {
            choice = menu.menupage();

            switch (choice) {
                case 1 -> {
                    int selection1;
                    do {
                        selection1 = menu.modifytutGroup();
                        switch (selection1) {
                            case 1 ->
                                addTut();
                            case 2 ->
                                removeTut();
                            case 3 ->
                                displayTut();
                            case 0 -> {
                            }
                            default ->
                                System.out.println(Validation.inValidSelection());
                        }
                    } while (selection1 != 0);
                }
                case 2 -> {
                    int selection2;
                    do {
                        selection2 = menu.modifyStd();
                        switch (selection2) {
                            case 1 ->
                                addStd();
                            case 2 ->
                                removeStd();
                            case 3 ->
                                changeGrp();
                            case 4 ->
                                displayStd();
                            case 0 -> {
                            }
                            default ->
                                System.out.println(Validation.inValidSelection());
                        }
                    } while (selection2 != 0);
                }
                case 3 ->
                    combinegrp();
                case 4 ->
                    generateReport();
                case 0 ->
                    System.out.println("Exiting the program");
                default ->
                    System.out.println(Validation.inValidChoice());
            }
        } while (choice != 0);
    }

}
