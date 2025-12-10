package Entity;

import ADT.List;
import ADT.ListInterface;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 *
 * @author lynxs
 */
public class Semester {
    SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/yyyy");
    
    private String year, month;
    private String semCode;
    private String startDate;
    private String endDate;
    
    private ListInterface<Course> courseProvided = new List<>();
    
    private boolean longSem;
    private final int longSemWeek = 14, shortSemWeek = 7;
    private int studyWeek;
    
    //constructor
    public Semester(boolean longSem) {
        this.longSem = longSem;
        startDate = formatDate.format(new Date());
        if(longSem){
            endDate = calEndDate(longSemWeek * 7, startDate);
        }else{
            endDate = calEndDate(shortSemWeek * 7, startDate);
        }
        
        //semester code
        this.year = String.format("%s%s%s%s", startDate.charAt(6),startDate.charAt(7),startDate.charAt(8),startDate.charAt(9));
        this.month = String.format("%s%s", startDate.charAt(3),startDate.charAt(4));
        this.semCode = String.format("%s%s",this.year, this.month);
    }
    
    public Semester(int studyWeek, String startDate){
        //semester duration
        this.studyWeek = studyWeek;
        this.startDate = startDate;
        endDate = calEndDate(studyWeek * 7, startDate);
        
        //semester code
        this.year = String.format("%s%s%s%s", startDate.charAt(6),startDate.charAt(7),startDate.charAt(8),startDate.charAt(9));
        this.month = String.format("%s%s", startDate.charAt(3),startDate.charAt(4));
        this.semCode = String.format("%s%s",this.year, this.month);
    }

    
    //Getter
    public ListInterface getCourseProvided() {
        return courseProvided;
    }    

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public int getStudyWeek() {
        return studyWeek;
    }

    public String getSemCode() {
        return semCode;
    }
    
    //Functions
    public String calEndDate(int semDay, String startdate){
        String s = startdate;
        int day = (s.charAt(0) - 48) * 10;
        day += (s.charAt(1) - 48);

        int month = (s.charAt(3) - 48) * 10;
        month += (s.charAt(4) - 48);

        int year = 0;
        year += (s.charAt(6) - 48) * 1000;
        year += (s.charAt(7) - 48) * 100;
        year += (s.charAt(8) - 48) * 10;
        year += (s.charAt(9) - 48);

        boolean leapYear = (year % 4 == 0);
        int extra = 0, next = 0;
        
        day += semDay;
        while(!(extra + next > day)){
            if(month == 4 || month == 6 || month == 9 || month == 11){
                if(day > 30){
                    extra += 30;
                }
                next = 31;
            }else if (month == 2){
                if(leapYear){
                    extra += 29;
                }else{
                    extra += 28;
                }
                next = 31;
            }else{
                extra += 31;
                next = 30;
            }
            
            if(month == 1){
                if(leapYear){
                    next = 29; 
                }else{
                    next = 28;
                }
            }
            if(month == 12){
                next = 31;
            }
            
            month++;
            if(month > 12){
                month -= 12;
                year++;
            }
        }
        day -= extra;
        
        String d;
        if(day < 10){
            d = String.format("0%d", day);
        }else{
            d = String.format("%2d", day);
        }
        String m;
        if(month < 10){
           m = String.format("0%d", month);
        }else{
            m = String.format("%2d", month);
        }
        String y = String.format("%4d", year);
        s = String.format("%2s/%2s/%4s", d, m, y);
        
        return s;
    }
    
    //Override
    @Override
    public String toString() {
        return String.format("""
               Semester Code: %s
               Start Date   : %s
               End Date     : %s
               Study Weeks  : %d            Study Days : %d
               """, semCode, startDate, endDate, studyWeek, studyWeek * 7);
    }
}
