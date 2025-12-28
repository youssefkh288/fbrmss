package ViewLayer;

import ControllerLayer.FacilityController;
import DomainLayer.Facility;
import java.util.*;

public class FacilityUI {
    private FacilityController controller;
    private Scanner scanner;

    public FacilityUI(FacilityController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Manage Facilities (UC06) ---");
            System.out.println("1. View All Facilities");
            System.out.println("2. Add New Facility");
            System.out.println("3. Delete Facility");
            System.out.println("4. Back to Main Menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    listFacilities();
                    break;
                case "2":
                    showAddFacilityForm();
                    break;
                case "3":
                    deleteFacility();
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void listFacilities() {
        List<Facility> facilities = controller.getAllFacilities();
        System.out.println("\n--- Facility List ---");
        System.out.printf("%-10s %-20s %-15s %-10s %-10s%n", "ID", "Name", "Type", "Status", "Price/Hr");
        System.out.println("-----------------------------------------------------------------------");
        for (Facility f : facilities) {
            System.out.printf("%-10s %-20s %-15s %-10s $%-9.2f%n", 
                f.getFacilityID(), 
                truncate(f.getName(), 20), 
                truncate(f.getType(), 15), 
                f.getStatus(), 
                f.getPricePerHour());
        }
    }

    private void showAddFacilityForm() {
        System.out.println("\n--- Add New Facility ---");
        
        Facility f = new Facility();
        
        System.out.print("Facility Name*: ");
        f.setName(scanner.nextLine());
        
        System.out.print("Facility Type* (e.g., Basketball Court): ");
        f.setType(scanner.nextLine());
        
        System.out.print("Location* (e.g., Building 1): ");
        f.setLocation(scanner.nextLine());
        
        System.out.print("Capacity (people)*: ");
        try {
            f.setCapacity(Integer.parseInt(scanner.nextLine()));
        } catch (NumberFormatException e) {
            f.setCapacity(0);
        }

        System.out.print("Price per Hour ($)*: ");
        try {
            f.setPricePerHour(Double.parseDouble(scanner.nextLine()));
        } catch (NumberFormatException e) {
            f.setPricePerHour(0.0);
        }
        
        System.out.print("Description: ");
        f.setDescription(scanner.nextLine());
        
        System.out.print("Amenities (comma separated, e.g. WiFi, Parking): ");
        String amenitiesStr = scanner.nextLine();
        if (!amenitiesStr.isEmpty()) {
            for (String amen : amenitiesStr.split(",")) {
                f.addAmenity(amen.trim());
            }
        }
        
        f.setStatus("Active"); // Default status per screenshot flow usually implies active upon creation
        
        controller.addNewFacility(f);
        System.out.println(">> Facility Added Successfully! (ID: " + f.getFacilityID() + ")");
    }

    private void deleteFacility() {
        System.out.print("Enter Facility ID to delete: ");
        String id = scanner.nextLine();
        controller.deleteFacility(id);
    }

    private String truncate(String str, int width) {
        if (str == null) return "";
        if (str.length() > width) {
            return str.substring(0, width - 3) + "...";
        }
        return str;
    }
}
