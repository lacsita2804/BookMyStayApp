/**
 * Use Case 7: Add-On Service Selection
 */

import java.util.*;

// ----- Reservation -----
class Reservation {
    int bookingId;
    String guestName;

    public Reservation(int bookingId, String guestName) {
        this.bookingId = bookingId;
        this.guestName = guestName;
    }
}

// ----- Add-On Service -----
class AddOnService {
    String serviceName;
    double cost;

    public AddOnService(String serviceName, double cost) {
        this.serviceName = serviceName;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return serviceName + " (₹" + cost + ")";
    }
}

// ----- Add-On Service Manager -----
class AddOnServiceManager {

    // Map: bookingId → List of services
    private Map<Integer, List<AddOnService>> serviceMap = new HashMap<>();

    // Add service to a reservation
    public void addService(int bookingId, AddOnService service) {
        serviceMap.putIfAbsent(bookingId, new ArrayList<>());
        serviceMap.get(bookingId).add(service);
    }

    // Get services for a reservation
    public List<AddOnService> getServices(int bookingId) {
        return serviceMap.getOrDefault(bookingId, new ArrayList<>());
    }

    // Calculate total cost
    public double calculateTotalCost(int bookingId) {
        double total = 0;
        for (AddOnService s : getServices(bookingId)) {
            total += s.cost;
        }
        return total;
    }

    // Display services
    public void displayServices(int bookingId) {

        List<AddOnService> services = getServices(bookingId);

        if (services.isEmpty()) {
            System.out.println("No add-on services selected.");
            return;
        }

        System.out.println("Add-On Services for Booking ID " + bookingId + ":");

        for (AddOnService s : services) {
            System.out.println("- " + s);
        }

        System.out.println("Total Add-On Cost: ₹" + calculateTotalCost(bookingId));
    }
}

// ----- Main -----
public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        // Sample reservation
        Reservation r1 = new Reservation(101, "Alice");

        AddOnServiceManager manager = new AddOnServiceManager();

        // Guest selects services
        manager.addService(101, new AddOnService("Breakfast", 200));
        manager.addService(101, new AddOnService("Airport Pickup", 500));
        manager.addService(101, new AddOnService("Extra Bed", 300));

        // Display selected services
        manager.displayServices(101);
    }
}