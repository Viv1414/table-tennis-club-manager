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
public class MemberManager {
    
    private int memberCount;
    private ArrayList<Member> memberList;

    public MemberManager() {
        memberList = new ArrayList<>();
        memberCount = 1; //starting from 1 because when making a member, I use the member count --> assuming that member has already been added
    }

    public void addMember(Member m) {
        memberList.add(m);
        memberCount++;
        
    }

    public void removeMember(int memberNum) {
        
        
        
        for (Member member : memberList) 
        {
           if (member.memberNum == memberNum)
           {
               memberList.remove(member);
               break;
           }
        }
        memberCount--;
        
        ArrayList<Member> tempList = new ArrayList<Member>(memberList);
        memberList = getRankedList();
        int ranking = 0;
        for (Member member : memberList) {
            ranking++;
            member.setRanking(ranking);
           
        }        
        
        memberList = tempList;
        memberList = getMemberSortedList();
        int memNum = 0;
        for (Member member : memberList){
            memNum++;
            member.setMemberNum(memNum);
        }
        displayMembers();
        
        /*
        
        
        
        Member m = getMember(memberNum);
        
        
        int oldRanking = m.getRanking();
        
        // 4 (1) vishwas, 1 (2) vivaan, 2 (3) shourya, 3 (4) max
        // 4 (1) vishwas, 1 (2) vivaan, 3 (3) max
        
        ArrayList<Member> oldList = getRankedList();
        
        for (int i = oldRanking+1; i < getMemberCount(); i++){
            oldList.get(i-1).setRanking(i-1);
        }
        
        memberList.remove(m);
        memberCount--;
        
        / *
        1 (2) vivaan, 2 (3) shourya, 3 (4) max, 4 (1) vishwas
        remove shourya
        i = 2, i < 3 + 1
        getMember(memberNum) = get(memberNum-1) = get(i-1) = get(1) = max
        set Max memberNum to 2
        
        * /
        for (int i = m.getMemberNum(); i < getMemberCount()+1; i++){
            getMember(i).setMemberNum(i);
        }
        
        // 1 (2) vivaan, 2 (4) max, 3 (1) vishwas


        
        displayMembers();
        
        
        */
                
                
                
    }

    public void updateRanking(int memberNum, int newRanking){
        Member m = getMember(memberNum);
        int oldRanking = m.getRanking();
        
        ArrayList<Member> oldList = getRankedList();
        
        if(newRanking > oldRanking){
            for (int i = oldRanking+1; i < newRanking+1; i++){
                oldList.get(i-1).setRanking(i-1);
            }
        }
        else{
            for (int i = newRanking; i < oldRanking; i++){
                oldList.get(i-1).setRanking(i+1);
            }
        }
        
        m.setRanking(newRanking);
        
        displayMembers();
    }
    
    public Member getMember(int memberNum){
        System.out.println(memberList.get(memberNum-1).firstName);
        return memberList.get(memberNum-1);
    }
    public ArrayList<Member> getMemberList() {
        System.out.println(memberList);
        return memberList;
    }

    public int getMemberCount(){
        return memberCount;
    }
    
    public void displayMembers() {
        for (Member member : memberList) {
            System.out.println("memNum: " + member.memberNum + " name: " + member.firstName + " " + member.lastName);
        }
    }
    
    public ArrayList<Member> getRankedList(){
        ArrayList<Member> rankedMemberList = new ArrayList<Member>(memberList);
        
        Collections.sort(rankedMemberList, Comparator.comparingInt(Member::getRanking));
        
        return rankedMemberList;
    }
    
    public ArrayList<Member> getSortedList(){
        ArrayList<Member> rankedMemberList = new ArrayList<Member>(memberList);
        
        Collections.sort(rankedMemberList, Comparator.comparingInt(Member::getPoints).reversed());
        
        for (int i = 0; i < rankedMemberList.size(); i++){
            rankedMemberList.get(i).setRanking(i+1);
        }
        
        return rankedMemberList;
    }
    
    public ArrayList<Member> getMemberSortedList(){
        ArrayList<Member> sortedMemberList = new ArrayList<Member>(memberList);
        
        for (int i = 0; i < sortedMemberList.size(); i++){
            sortedMemberList.get(i).setMemberNum(i+1);
        }
        
        Collections.sort(sortedMemberList, Comparator.comparingInt(Member::getMemberNum));
        
        
        
        return sortedMemberList;
    }
    
    public void updatePoints(int memberNum, int newPoints){
        memberList = getRankedList();
        for (Member member : memberList){
            if(member.memberNum == memberNum){
                member.setPoints(newPoints);
                break;
            }
        }
        
                
        /*
                
                
        Member m = getMember(memberNum);
        
        m.setPoints(newPoints);
        
        ArrayList<Member> sortedList = getSortedList();
        
        for (int i = 1; i < sortedList.size()+1; i++){
            sortedList.get(i-1).setRanking(i);
        }
        
        displayMembers();
        
        */
    }
    
}
