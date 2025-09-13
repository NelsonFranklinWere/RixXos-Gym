package texasgym;

import java.util.ArrayList;
import java.util.List;

public class MemberManager {
    private List<Member> members;
    private int nextId = 1;

    public MemberManager() {
        members = new ArrayList<>();
    }

    public void addMember(String name, int age, String membershipType) {
        Member member = new Member(nextId++, name, age, membershipType);
        members.add(member);
    }

    public List<Member> getAllMembers() {
        return members;
    }

    public Member getMemberById(int id) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    public boolean updateMember(int id, String name, int age, String membershipType) {
        Member member = getMemberById(id);
        if (member != null) {
            member.setName(name);
            member.setAge(age);
            member.setMembershipType(membershipType);
            return true;
        }
        return false;
    }

    public boolean deleteMember(int id) {
        Member member = getMemberById(id);
        if (member != null) {
            members.remove(member);
            return true;
        }
        return false;
    }
} 