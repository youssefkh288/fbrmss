package ViewLayer;

import ControllerLayer.MemberController;
import DomainLayer.Member;
import java.util.Scanner;

public class MemberUI {
    private MemberController controller;

    public MemberUI(MemberController controller) {
        this.controller = controller;
    }

    public void start() {
        System.out.println("Welcome to Member System");
        // Simple manual test flow for walking skeleton
        System.out.println("Registering a new member...");
        controller.registerMember("101", "John Doe", "john@example.com");
        
        System.out.println("Retrieving member 101...");
        Member member = controller.getMemberDetails("101");
        
        if (member != null) {
            System.out.println("Found Member: " + member.toString());
        } else {
            System.out.println("Member not found.");
        }
    }
}
