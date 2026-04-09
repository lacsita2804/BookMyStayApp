import java.util.*;

// Custom Exception
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Inventory
class RoomInventory {
    private Map<String, Integer> rooms = new HashMap<>();

    public RoomInventory() {
        rooms.put("Single Room", 2);
        rooms.put("Double Room", 1);
    }

    public void validateRoom(String type) throws InvalidBookingException {
        if (!rooms.containsKey(type)) {
            throw new InvalidBookingException("Invalid Room Type!");
        }
        if (rooms.get(type) <= 0) {
            throw new InvalidBookingException("No rooms available!");
        }
    }

    public void bookRoom(String type) {
        rooms.put(type, rooms.get(type) - 1);
    }
}

// Main
public class UseCase9ErrorHandlingValidation {
    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        try {
            String roomType = "Suite Room"; // invalid case
            inventory.validateRoom(roomType);
            inventory.bookRoom(roomType);

            System.out.println("Booking successful!");

        } catch (InvalidBookingException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}