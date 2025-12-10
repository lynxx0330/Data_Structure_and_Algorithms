
package Control;


import ADT.List;
import ADT.ListInterface;
import DAO.CentralDAO;
import DAO.CourseList;
import Entity.Course;
import Entity.Student;
import java.io.Serializable;


/**
 *
 * @author Justin Chan Lok Hang
 */


public class Central implements Serializable {
    private static final long serialVersionUID = -6907678275858961226L;
    private static Central instance=null;
    public ListInterface<Course> courses = new List<>();
    public ListInterface<Student> students = new List<>();
    
    private Central(){
        
    }
    
    
    public static Central getInstance(){
        if (Central.instance!=null){
            return Central.instance;
        }
        
        Central.instance=CentralDAO.retrieveFromFile();
        if (Central.instance==null){
            Central.instance=new Central();
        }
        
        if (Central.instance.courses.isEmpty()){
             Central.instance.courses=CourseList.getCourseList();
        }
        return Central.instance;
    }
    
}
