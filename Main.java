import ControllerLayer.MemberController;
import DataLayer.MemberDAO;
import ViewLayer.MemberUI;
import ControllerLayer.FacilityController;
import DataLayer.FacilityDAO;
import ViewLayer.FacilityUI;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Wire up Dependencies
        MemberDAO memberDAO = new MemberDAO();
        MemberController memberController = new MemberController(memberDAO);
        MemberUI memberUI = new MemberUI(memberController);

        FacilityDAO facilityDAO = new FacilityDAO();
        FacilityController facilityController = new FacilityController(facilityDAO);
        FacilityUI facilityUI = new FacilityUI(facilityController);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Legacy Sports Club System ---");
            System.out.println("1. Member Management (Walking Skeleton)");
            System.out.println("2. Manage Facilities (UC06)");
            System.out.println("3. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    memberUI.start();
                    break;
                case "2":
                    facilityUI.start();
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
