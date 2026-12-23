package main;

import model.Event;
import model.Venue;
import service.EventManager;
import view.LoginView;

public class Main {

    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

        System.out.println("=== 1. ADD OPERATION ===");
        Venue demoHall = new Venue(99, "Demo Hall", 30, "Floor 2");
        manager.addEvent(new Event(104, "Java Data Structures Seminar", "Education", "2026-12-01", "2026-12-02", demoHall));

        System.out.println("\n=== 2. DISPLAY OPERATION (DOUBLY LINKED LIST) ===");
        manager.displayAllEvents();

        System.out.println("\n=== 3. SEARCH OPERATION ===");
        Event found = manager.findEventById(104);
        if (found != null) {
            System.out.println("Found Event: " + found.getTitle());
        }

        System.out.println("\n=== 4. UPDATE OPERATION ===");
        manager.updateEvent(104, "Advanced Algorithms & DS Seminar", "Computer Science", "2026-12-05", "2026-12-06");
        manager.findEventById(104).displayEventDetails();

        System.out.println("\n=== 5. DELETE OPERATION ===");
        manager.deleteEvent(104);
        System.out.println("Events count after deletion: " + manager.getEventCount());

        java.awt.EventQueue.invokeLater(() -> new LoginView().setVisible(true));
    }
}