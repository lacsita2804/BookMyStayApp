import java.util.*;

class BookingService {

    private Map<Integer, String> bookings = new HashMap<>();
    private Stack<String> rollbackStack = new Stack<>();
    private Map<String, Integer> inventory = new HashMap<>();

    public BookingService() {
        inventory.put("Single Room", 2);
    }

    public void book(int id, String type) {
        if (inventory.get(type) > 0) {
            bookings.put(id, type);
            inventory.put(type, inventory.get(type) - 1);
            rollbackStack.push(type);
            System.out.println("Booked: " + id);
        }
    }

    public void cancel(int id) {
        if (!bookings.containsKey(id)) {
            System.out.println("Invalid Booking ID");
            return;
        }

        String type = bookings.remove(id);
        inventory.put(type, inventory.get(type) + 1);
        rollbackStack.pop();

        System.out.println("Cancelled: " + id);
    }
}

public class UseCase10BookingCancellation {
    public static void main(String[] args) {

        BookingService service = new BookingService();

        service.book(101, "Single Room");
        service.cancel(101);
    }
}