package DomainLayer;

import java.io.*;
import java.util.*;

/**
 * 
 */
public class Booking {

    /**
     * Default constructor
     */
    public Booking() {
    }

    /**
     * 
     */
    private String bookingID;

    /**
     * 
     */
    private TimeSlot startTime;

    /**
     * 
     */
    private TimeSlot endTime;

    /**
     * 
     */
    private String status;

    /**
     * 
     */
    private Date creationDate;

    /**
     * 
     */
    private Date date;

    /**
     * 
     */
    private Currency totalPrice;

    /**
     * 
     */
    public Member member;
    public Facility facility;
    public Invoice invoice;
    public List<Transaction> transactions;

    public double calculateFinalPrice() {
        // TODO implement here
        return 0.0d;
    }

    public void confirm() {
        // TODO implement here
    }

    public void cancel() {
        // TODO implement here
    }
}