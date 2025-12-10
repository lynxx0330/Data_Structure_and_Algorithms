/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import ADT.List;
import ADT.ListInterface;
import Entity.AssignmentTeam;

/**
 *
 * @author User
 */

public class AssTeamList {
    private static ListInterface<AssignmentTeam> assTeamList = new List<>();
    
    public AssTeamList() {
        if(assTeamList.isEmpty()){
            readAssTeam();
        }
    }
    
    
    public void readAssTeam() {
        assTeamList.add(new AssignmentTeam("Team 1", "DSA", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Team 2", "DSA", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Team 3", "DSA", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Team 4", "DSA", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Team 5", "DSA", "RSW1S1G1"));
        
        assTeamList.add(new AssignmentTeam("Zero One", "DSA", "RSW1S1G2"));
        assTeamList.add(new AssignmentTeam("Zero Two", "DSA", "RSW1S1G2"));
        assTeamList.add(new AssignmentTeam("Zero Three", "DSA", "RSW1S1G2"));
        assTeamList.add(new AssignmentTeam("Zero Four", "DSA", "RSW1S1G2"));
        assTeamList.add(new AssignmentTeam("Zero Five", "DSA", "RSW1S1G2"));
        
        assTeamList.add(new AssignmentTeam("ONE ON ONE", "DSA", "RSW1S1G3"));
        assTeamList.add(new AssignmentTeam("ONE ON TWO", "DSA", "RSW1S1G3"));
        assTeamList.add(new AssignmentTeam("ONE ON THREE", "DSA", "RSW1S1G3"));
        assTeamList.add(new AssignmentTeam("ONE ON FOUR", "DSA", "RSW1S1G3"));
        assTeamList.add(new AssignmentTeam("ONE ON FIVE", "DSA", "RSW1S1G3"));
        
        assTeamList.add(new AssignmentTeam("First", "DSA", "RSW1S1G4"));
        assTeamList.add(new AssignmentTeam("Second", "DSA", "RSW1S1G4"));
        assTeamList.add(new AssignmentTeam("Third", "DSA", "RSW1S1G4"));
        assTeamList.add(new AssignmentTeam("Fouth", "DSA", "RSW1S1G4"));
        assTeamList.add(new AssignmentTeam("Fifth", "DSA", "RSW1S1G4"));
        
        assTeamList.add(new AssignmentTeam("Satu", "CMI", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Dua", "CMI", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Tiga", "CMI", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Empat", "CMI", "RSW1S1G1"));
        assTeamList.add(new AssignmentTeam("Lima", "CMI", "RSW1S1G1"));
    }

    public static ListInterface<AssignmentTeam> getAssTeamList() {
        return assTeamList;
    }
    

}