package Entity;

import java.io.Serializable;

/**
 *
 * @author lynxs
 */
public class Student implements Serializable{
   
    private String studName;
    private String studID;
    private int age;
    private double mass;
    private double height;
    
    private String tutGroup;
    private String assTeam;

    public Student(String studName, String studID, int age,double mass, double height) {
        this.studName = studName;
        this.studID = studID;
        this.age = age;
        this.mass = mass;
        this.height = height;
    }

    public Student(String studName, String studID, int age, double mass, double height, String tutGroup, String assTeam) {
        this.studName = studName;
        this.studID = studID;
        this.age = age;
        this.mass = mass;
        this.height = height;
        this.tutGroup = tutGroup;
        this.assTeam = assTeam;
    }
    
    public Student(String studID, String studName, String tutGroup){
        this.studID = studID;
        this.studName = studName;
        this.tutGroup = tutGroup;

        this.height = 0.0;
        this.mass = 0.0;
        this.age = 0;
    }
       
    public String getStuname() {
        return studName;
    }

    public void setStuname(String stuname) {
        this.studName = stuname;
    }

    public String getStdid() {
        return studID;
    }

    public void setStdid(String Stdid) {
        this.studID = Stdid;
    }

    //Incompatible setter getter

    public String getStudName() {
        return studName;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public String getStudID() {
        return studID;
    }

    public void setStudID(String studID) {
        this.studID = studID;
    }
    
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getMass() {
        return mass;
    }

    public void setMass(double mass) {
        this.mass = mass;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String getTutGroup() {
        return tutGroup;
    }

    public void setTutGroup(String tutGroup) {
        this.tutGroup = tutGroup;
    }

    public String getAssTeam() {
        return assTeam;
    }

    public void setAssTeam(String assTeam) {
        this.assTeam = assTeam;
    }

    //Overrides
    
    @Override
    public String toString() {
        return String.format("""
                             Student Name     : %s
                             Student ID       : %s
                             Student Age      : %d
                             Student's Height : %.1f cm
                             Student's Mass   : %.1f kg
                             """, studName, studID, age, height, mass);
    }
    
    @Override
    public boolean equals (Object object){
        if (!(object instanceof Student)){
            return false;
        }
        Student student =(Student)object;
        return student.getStudName().equals(this.studName) && student.getStudID().equals(this.studID);
    }
    
}
