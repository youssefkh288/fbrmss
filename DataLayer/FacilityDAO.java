package DataLayer;

import DomainLayer.Facility;
import java.util.*;

public class FacilityDAO {
    private Map<String, Facility> facilities = new HashMap<>();

    public FacilityDAO() {
        // Seed some data for testing
        Facility court = new Facility("FAC001", "Basketball Court A", "Basketball Court", "Building 1, Ground Floor", 10, 30.00, "Active");
        court.addAmenity("WiFi");
        court.addAmenity("Air Conditioning");
        court.addAmenity("Lockers");
        facilities.put(court.getFacilityID(), court);

        Facility meetingRoom = new Facility("FAC002", "Executive Meeting Room", "Meeting Room", "Building 2, 3rd Floor", 15, 45.00, "Active");
        meetingRoom.addAmenity("WiFi");
        meetingRoom.addAmenity("Projector");
        meetingRoom.addAmenity("Whiteboard");
        facilities.put(meetingRoom.getFacilityID(), meetingRoom);
    }

    public void save(Facility facility) {
        if (facility.getFacilityID() == null || facility.getFacilityID().isEmpty()) {
            facility.setFacilityID("FAC" + String.format("%03d", facilities.size() + 1));
        }
        facilities.put(facility.getFacilityID(), facility);
        System.out.println("Facility saved: " + facility.getName());
    }

    public void update(Facility facility) {
        if (facilities.containsKey(facility.getFacilityID())) {
            facilities.put(facility.getFacilityID(), facility);
            System.out.println("Facility updated: " + facility.getName());
        } else {
            System.out.println("Error: Facility not found.");
        }
    }

    public void delete(String id) {
        facilities.remove(id);
        System.out.println("Facility deleted: " + id);
    }

    public Facility findById(String id) {
        return facilities.get(id);
    }

    public List<Facility> findAll() {
        return new ArrayList<>(facilities.values());
    }
    
    // Stub for search to satisfy original interface calls (if any)
    public List<Facility> search(Map<String, Object> criteria) {
        return findAll(); 
    }
}