package DomainLayer;

import java.util.*;

public class Facility {
    private String facilityID;
    private String name;
    private String type;
    private String location;
    private int capacity;
    private double pricePerHour;
    private String description;
    private String status; // Active, Inactive, Maintenance
    private List<String> amenities;
    private String imageUrl;

    public Facility() {
        this.amenities = new ArrayList<>();
    }

    public Facility(String facilityID, String name, String type, String location, int capacity, double pricePerHour, String status) {
        this.facilityID = facilityID;
        this.name = name;
        this.type = type;
        this.location = location;
        this.capacity = capacity;
        this.pricePerHour = pricePerHour;
        this.status = status;
        this.amenities = new ArrayList<>();
    }

    // Getters and Setters
    public String getFacilityID() { return facilityID; }
    public void setFacilityID(String facilityID) { this.facilityID = facilityID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(double pricePerHour) { this.pricePerHour = pricePerHour; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public List<String> getAmenities() { return amenities; }
    public void setAmenities(List<String> amenities) { this.amenities = amenities; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public void addAmenity(String amenity) {
        if (!this.amenities.contains(amenity)) {
            this.amenities.add(amenity);
        }
    }

    @Override
    public String toString() {
        return "Facility{" +
                "id='" + facilityID + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", location='" + location + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}