package ControllerLayer;

import DomainLayer.Facility;
import DataLayer.FacilityDAO;
import java.util.List;

public class FacilityController {
    private FacilityDAO facilityDAO;

    public FacilityController(FacilityDAO facilityDAO) {
        this.facilityDAO = facilityDAO;
    }

    public void addNewFacility(Facility facility) {
        facilityDAO.save(facility);
    }

    public List<Facility> getAllFacilities() {
        return facilityDAO.findAll();
    }

    public Facility getFacilityById(String id) {
        return facilityDAO.findById(id);
    }

    public void deleteFacility(String id) {
        facilityDAO.delete(id);
    }
}