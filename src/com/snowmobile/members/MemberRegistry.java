package com.snowmobile.members;

import java.util.ArrayList;
import java.util.List;

public class MemberRegistry {
    private ArrayList<Member> members = new ArrayList<>();

    public void addMember(Member member){
        members.add(member);
    }

    public Member findMemberById(int id){
        for (Member m : members){
            if (m.getId() == id){
                return m;
            }
        }
        return null;
    }

    public void listMembers(){
        if (members.isEmpty()){
            System.out.println("Tyvärr.. Inga medelmmar finns registrerade..");
            return;
        }
        for (Member m : members){
            System.out.println(m.printInfo());
        }
    }
    public List<Member> getAllMembers(){
        return members;
    }
}
