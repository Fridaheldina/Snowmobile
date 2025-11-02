package com.snowmobile.service;

import com.snowmobile.rental.Rental;
import com.snowmobile.members.Member;
import com.snowmobile.members.MemberRegistry;

public class MembershipService {
    private MemberRegistry registry;

    public MembershipService(){
    }

    public MembershipService(MemberRegistry registry){
        this.registry = registry;
    }

    public MemberRegistry getRegistry() {
        return registry;
    }

    public Member registerMember(String name, String level, int id){
        Member member = new Member(id,name,level);
        registry.addMember(member);
        return member;
    }

    public void showMemberHistory(int memberId){
        Member member = registry.findMemberById(memberId);
        if (member == null){
            System.out.println("Ingen medlem hittades tyvärr med ID-numret: " + memberId);
            return;
        }
        System.out.println("Historik för: " + member.getName());
        if (member.getRentalHistory().isEmpty()){
            System.out.println("Tyvärr.. Ingen hyreshistorik finns ännu..");
        } else {
            for (Rental r : member.getRentalHistory()){
                System.out.println(" - " + r.rentalSummary());
            }
        }
    }
}
