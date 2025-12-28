package ControllerLayer;

import DomainLayer.Member;
import DataLayer.MemberDAO;

public class MemberController {
    private MemberDAO memberDAO;

    public MemberController(MemberDAO memberDAO) {
        this.memberDAO = memberDAO;
    }

    public void registerMember(String id, String name, String email) {
        Member newMember = new Member(id, name, email);
        memberDAO.addMember(newMember);
    }

    public Member getMemberDetails(String id) {
        return memberDAO.getMember(id);
    }
}
