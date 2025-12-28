package DomainLayer;

import java.io.*;
import java.util.*;

/**
 * 
 */
public class Invoice {

    /**
     * Default constructor
     */
    public Invoice() {
    }

    /**
     * 
     */
    private String invoiceID;

    /**
     * 
     */
    private Date issueDate;

    /**
     * 
     */
    private String lineItems;

    /**
     * 
     */
    private double finalAmount;

    /**
     * 
     */
    public Booking booking;

    public File generatePDF() {
        // TODO implement here
        return null;
    }

}