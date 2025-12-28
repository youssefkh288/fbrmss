package DomainLayer;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 
 */
public class Transaction {

    /**
     * Default constructor
     */
    public Transaction() {
    }

    /**
     * 
     */
    private String transactionID;

    /**
     * 
     */
    private String type;

    /**
     * 
     */
    private LocalDateTime date;

    /**
     * 
     */
    private String gatewayRefID;

    /**
     * 
     */
    private double amount;

    /**
     * 
     */
    public Booking booking;

    /**
     * @return
     */
    public boolean process() {
  
        return false;
    }

}