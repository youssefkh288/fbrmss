package DataLayer;

import DomainLayer.Member;
import java.util.*;

public class MemberDAO {
    private Map<String, Member> members = new HashMap<>();

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
        System.out.println("Member added to database: " + member.getName());
    }

    public Member getMember(String id) {
        return members.get(id);
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }
}
