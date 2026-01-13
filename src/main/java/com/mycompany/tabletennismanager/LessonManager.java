/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tabletennismanager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 *
 * @author vivaangoel
 */
public class LessonManager {
    
    private int lessonCount;
    private ArrayList<Lesson> lessonList;

    public LessonManager() {
        lessonList = new ArrayList<>();
        lessonCount = 0; //starting from 1 because when making a member, I use the member count --> assuming that member has already been added
    }

    public void addALesson(Lesson l) {
        lessonList.add(l);
        lessonCount++;
        
    }

    public void removeLesson(String title) {
        Lesson l = getLesson(title);
        
        lessonList.remove(l);
        lessonCount--;
        
        
    }

    
    
    public Lesson getLesson(String title){
        
        for (Lesson lesson : lessonList) {
            if (lesson.getTitle().equals(title)) {
                return lesson; 
            }
        }
        
        System.out.println("no such lesson");
        return null;
    }
    public ArrayList<Lesson> getLessonList() {
        System.out.println(lessonList);
        return lessonList;
    }

    public int getLessonCount(){
        return lessonCount;
    }
    
    
}
