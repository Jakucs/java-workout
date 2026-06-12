package com.codecool;

import java.util.ArrayList;
import java.util.List;

public class FitnessClub {
    private List<Member> members;

    public FitnessClub(List<Member> members){
        this.members = members;
    }

    public void addMembers(Member member){
        this.members = new ArrayList<>();
        this.members.add(member);
    }

    public boolean memberExist(Member member){
        for(Member m: members){
            if(m.getName().equals(member.getName())){
                return true;
            }
        }
        return false;
    }

    public List<Member> searchMembersByEquipment(Equipment equipment){
        List<Member> memberList = new ArrayList<>();
        for(Member m: members){
            if(m.checkEquipmentUsed(equipment)){
                memberList.add(m);
            }
        }
        return memberList;
    }

    public List<Member> searchMembersByMembershipAndMinimumTotalWorktime(Membership membership, int minutes){
        List<Member> memberList = new ArrayList<>();
        for(Member m: members){
            if(m.getMemberShip().equals(membership) && m.getTotalWorkoutTime()>=minutes){
                memberList.add(m);
            }
        }
        return memberList;
    }
}
