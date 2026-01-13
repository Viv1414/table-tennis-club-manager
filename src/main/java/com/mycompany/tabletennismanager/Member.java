package com.mycompany.tabletennismanager;

import java.util.ArrayList;

public class Member {
     
    // ATTRIBUTES
    public int memberNum;
    public String firstName;
    public String lastName;
    public String gender; 
    public String skillLevel; 
    public int ranking;
    public String team;
    public int points;
    
    
    // CONSTRUCTORS
    
    public Member(int mN, String fN, String lN, int g, int sL, int r, int t, int p) {
    	memberNum = mN;
    	firstName = fN;
    	lastName = lN;
    	ranking = r;
        points = p;
        
        //none, singles 1, doubles 2
        
        if(g == 0){
            gender = "Male";
        }
        else {
            gender = "Female";
        }
    	
        if (sL == 0){
            skillLevel = "Beginner";
        }
        else if (sL == 1){
            skillLevel = "Intermediate";
        }
        else {
            skillLevel = "Advanced";
        }
        
        if (t == 0){
            team = "Singles";
        }
        else if (t == 1){
            team = "Doubles";
        }
        else {
            team = "N/A";
        }
    }

    // METHODS
    
    public int getMemberNum() {
    	return memberNum;
    }
    
    public void setMemberNum(int m) {
        memberNum = m;
    }
    
    public String getFirstName() {
    	return firstName;
    }
    
    public void setFirstName(String fN) {
        firstName = fN;
    }
    
    public String getLastName() {
    	return lastName;
    }
    
    public void setLastName(String lN) {
        lastName = lN;
    }
    
    public String getGender() {
        return gender;
    }
    
    public int getIGender() {
        if(gender.equals("Male")){
            return 0;
        }
        else{
            return 1;
        }
    }
    
    public void setGender(int g) {
        if(g == 0){
            gender = "Male";
        }
        else {
            gender = "Female";
        }
    }
    
    public String getSkillLevel() {
        return skillLevel;
    }
    
    public int getISkillLevel() {
        if(skillLevel.equals("Beginner")){
            return 0;
        }
        else if(skillLevel.equals("Intermediate")){
            return 1;
        }
        else{
            return 2;
        }
    }
    
    
    public void setSkillLevel(int sL) {
        if (sL == 0){
            skillLevel = "Beginner";
        }
        else if (sL == 1){
            skillLevel = "Intermediate";
        }
        else {
            skillLevel = "Advanced";
        }
    }
    
    public int getRanking() {
        return ranking;
    }
    
    public void setRanking(int r){
        ranking = r;
    }
    
    public String getTeam() {
        return team;
    }
    
    public int getITeam() {
        if(team.equals("Singles")){
            return 0;
        }
        else if(team.equals("Doubles")){
            return 1;
        }
        else{
            return 2;
        }
    }
    
    public void setTeam(int t) {
        if (t == 0){
            team = "Singles";
        }
        else if (t == 1){
            team = "Doubles";
        }
        else {
            team = "N/A";
        }
    }
    
    public int getPoints() {
        return points;
    }
    
    public void setPoints(int p){
        points = p;
    }
    
}
