package Utility;

/**
 *
 * @author lynxs
 */
public class UIMessage {
    public String inValidInput(){
        return "\nInvalid Input\n";
    }
    
    public String modifyFail(){
        return "\nModify Fail\n";
    }
    
    public String createFail(){
        return "\nCreate Fail.\n";
    }
    
    public String notFound(){
        return "Not Found\n";
    }
    
    public String pressEnterKey(){
        return "\nPress Enter Key To Continue..";
    }
    
    public String created(String s){
        return String.format("\n%s Created.\n", s);
    }
    
    public String modified(String s){
        return String.format("\n%s Modified.\n", s);
    }
    
    public String added(String s){
        return String.format("\n%s Added.\n", s);
    }
    
    public String removed(String s){
        return String.format("\n%s Removed.\n", s);
    }
    
    public String fail(String s){
        return String.format("\n%s Failed.\n", s);
    }
    
    public String successful(String s){
        return String.format("\n%s Successful.\n", s);
    }
}
