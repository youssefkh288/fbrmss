package DataLayer;

import DomainLayer.Booking;
import DomainLayer.Facility;
import DomainLayer.TimeSlot;

import java.io.*;
import java.util.*;

public class BookingDAO {

    public BookingDAO() {
    }

    public void save(Booking b) {
        // TODO implement here
    }

    public List<Booking> findByMember(String id) {
        // TODO implement here
        return null;
    }

    public List<Booking> findOverlapping(Facility f, TimeSlot start, TimeSlot end) {
        // TODO implement here
        return null;
    }

    public List<Booking> findAll() {
        // TODO implement here
        return null;
    }
}