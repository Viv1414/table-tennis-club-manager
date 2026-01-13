/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tabletennismanager;

/**
 *
 * @author vivaangoel
 */
public class Lesson {
    private int month;
    private int day;
    private String skillLevel;
    private String title;
    private String description;


    public Lesson (int m, int d, int sL, String t, String desc){

        
        month = m;
        day = d;
        
        /*
        if(date < 32){
            month = "January";
            day = date;
        }
        else if (date < 60){
            month = "February";
            day = date - 31;
        }
        else if (date < 91){
            month = "March";
            day = date - 59;
        }
        else if (date < 121){
            month = "April";
            day = date - 90;
        }
        else if (date < 152){
            month = "May";
            day = date - 120;
        }
        else if (date < 182){
            month = "June";
            day = date - 151;
        }
        else if (date < 213){
            month = "July";
            day = date - 181;
        }
        else if (date < 244){
            month = "August";
            day = date - 212;
        }
        else if (date < 274){
            month = "September";
            day = date - 243;
        }
        else if (date < 305){
            month = "October";
            day = date - 273;
        }
        else if (date < 335){
            month = "November";
            day = date - 304;
        }
        else{
            month = "December";
            day = date - 334;
        }
        
        */
        
        if (sL == 0){
            skillLevel = "Beginner";
        }
        else if (sL == 1){
            skillLevel = "Intermediate";
        }
        else {
            skillLevel = "Advanced";
        }
        
        title = t;
        description = desc;
        
    }

    
    public int getMonth() {
    	return month;
    }
    
    public void setMonth(int m) {
        month = m;
    }
    
    public int getDay() {
    	return day;
    }
    
    public void setDay(int d) {
        day = d;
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
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String t){
        title = t;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String d) {
        description = d;
    }
    
    
}