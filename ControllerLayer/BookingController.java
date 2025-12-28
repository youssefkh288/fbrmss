package ControllerLayer;

import DomainLayer.Member;
import DomainLayer.Facility;
import DomainLayer.Booking;
import DomainLayer.TimeSlot;

import java.io.*;
import java.util.*;

/**
 * 
 */
public class BookingController {

    /**
     * Default constructor
     */
    public BookingController() {
    }



    /**
     * @param date 
     * @param type 
     * @return
     */
    public List<Facility> getAvailableFacilities(Date date, String type) {
        // TODO implement here
        return null;
    }

    /**
     * @param m 
     * @param f 
     * @param time 
     * @return
     */
    public Boolean validateBookingRequest(Member m, Facility f, TimeSlot time) {
        // TODO implement here
        return null;
    }

    /**
     * @param m 
     * @param f 
     * @param time 
     * @return
     */
    public Booking createBooking(Member m, Facility f, TimeSlot time) {
        // TODO implement here
        return null;
    }

    /**
     * @param b 
     * @return
     */
    public Boolean cancelBooking(Booking b) {
        // TODO implement here
        return null;
    }

}