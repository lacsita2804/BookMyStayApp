import java.util.*;

class BookingSystem {

    private int rooms = 2;

    public synchronized void book(String name) {
        if (rooms > 0) {
            System.out.println(name + " booked room");
            rooms--;
        } else {
            System.out.println(name + " failed");
        }
    }
}

class UserThread extends Thread {
    BookingSystem system;
    String name;

    public UserThread(BookingSystem system, String name) {
        this.system = system;
        this.name = name;
    }

    public void run() {
        system.book(name);
    }
}

public class UseCase11ConcurrentBookingSimulation {
    public static void main(String[] args) {

        BookingSystem system = new BookingSystem();

        new UserThread(system, "Alice").start();
        new UserThread(system, "Bob").start();
        new UserThread(system, "Charlie").start();
    }
}