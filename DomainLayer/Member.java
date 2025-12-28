package DomainLayer;

import java.io.*;
import java.util.*;

public class Member {

    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String accountStatus;

    public Booking booking;
    public MembershipStatus membershipStatus;

    public Member() {
    }

    public Member(String memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void register() {
        // TODO implement here
    }

    public void updateProfile() {
        // TODO implement here
    }

    public List<Booking> getBookingHistory() {
        // TODO implement here
        return null;
    }

    @Override
    public String toString() {
        return "Member{" +
                "memberId='" + memberId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}