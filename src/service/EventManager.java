package service;

import datastructure.CustomSinglyLinkedList;
import datastructure.EventDoublyLinkedList;
import exception.CapacityExceededException;
import model.Attendee;
import model.Event;
import model.Registration;
import model.Session;
import model.Speaker;
import model.Ticket;
import model.Venue;

public class EventManager {

    private static EventManager instance;

    private final EventDoublyLinkedList eventList;
    private final CustomSinglyLinkedList<Registration> registrationList;
    private final CustomSinglyLinkedList<Ticket> ticketList;
    private final CustomSinglyLinkedList<Venue> venueList;
    private final CustomSinglyLinkedList<Session> sessionList;
    private int nextRecordId = 2001;

    public EventManager() {
        this.eventList = new EventDoublyLinkedList();
        this.registrationList = new CustomSinglyLinkedList<>();
        this.ticketList = new CustomSinglyLinkedList<>();
        this.venueList = new CustomSinglyLinkedList<>();
        this.sessionList = new CustomSinglyLinkedList<>();
    }

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
            instance.loadSampleData();
        }
        return instance;
    }

    private void loadSampleData() {
        Venue mainHall = new Venue(1, "Main Hall", 150, "Building A");
        Venue techLab = new Venue(2, "Workshop Lab 1", 40, "Building B");
        venueList.add(mainHall);
        venueList.add(techLab);

        Event e1 = new Event(101, "AI Tech Conference", "Technology", "2026-10-15", "2026-10-16", mainHall);
        Event e2 = new Event(102, "Data Structures Workshop", "Education", "2026-11-01", "2026-11-02", techLab);
        Event e3 = new Event(103, "Cybersecurity Summit", "Security", "2026-11-20", "2026-11-21", mainHall);
        eventList.addEvent(e1);
        eventList.addEvent(e2);
        eventList.addEvent(e3);

        Session s1 = new Session(1, "Opening Keynote: Future of AI", "10:00 AM", "11:30 AM");
        s1.addSpeaker(new Speaker(1, "Ahmed", "Al-Mansoor", "771000000", "ahmed@conf.com", "Artificial Intelligence"));
        sessionList.add(s1);

        try {
            Attendee sampleAttendee = new Attendee(1, "Sara", "Ali", "772000000", "sara@mail.com", "Engineer");
            int firstId = generateNextId();
            registerAttendeeToEvent(firstId, firstId, "2026-09-10", "VIP", 50.0, sampleAttendee, e1);
        } catch (CapacityExceededException ignored) {
        }
    }

    public int generateNextId() {
        return nextRecordId++;
    }

    // --- Authentication ---
    public boolean authenticateUser(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        return (username.equalsIgnoreCase("bayan") && password.equals("1234")) ||
                (username.equalsIgnoreCase("admin") && password.equals("1234")) ||
                (username.equals("1") && password.equals("1"));
    }

    // --- Events (Doubly Linked List) ---
    public boolean addEvent(Event event) {
        boolean added = eventList.addEvent(event);
        if (added) {
            System.out.println("Event added successfully: " + event.getTitle());
        } else {
            System.out.println("Failed to add event (null or duplicate ID).");
        }
        return added;
    }

    public void displayAllEvents() {
        eventList.displayEvents();
    }

    public void displayAllEventsReverse() {
        eventList.displayEventsReverse();
    }

    public Event[] getAllEvents() {
        return eventList.toArray();
    }

    public Event[] getAllEventsReverse() {
        return eventList.toArrayReverse();
    }

    public Event findEventById(int eventId) {
        return eventList.searchById(eventId);
    }

    public Event findEventByTitle(String keyword) {
        return eventList.searchByTitle(keyword);
    }

    public boolean updateEvent(int eventId, String newTitle, String newCategory, String newStartDate, String newEndDate) {
        return eventList.updateEvent(eventId, newTitle, newCategory, newStartDate, newEndDate);
    }

    public boolean deleteEvent(int eventId) {
        return eventList.deleteEvent(eventId);
    }

    public int getEventCount() {
        return eventList.getSize();
    }

    // --- Venues (Custom Singly Linked List) ---
    public boolean addVenue(Venue venue) {
        if (venue == null || findVenueById(venue.getVenueId()) != null) {
            return false;
        }
        venueList.add(venue);
        return true;
    }

    public Venue findVenueById(int venueId) {
        CustomSinglyLinkedList.Node<Venue> current = venueList.getHead();
        while (current != null) {
            if (current.data.getVenueId() == venueId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateVenue(int venueId, String name, int capacity, String location) {
        Venue target = findVenueById(venueId);
        if (target == null) {
            return false;
        }
        if (name != null && !name.trim().isEmpty()) {
            target.setName(name.trim());
        }
        if (capacity > 0) {
            target.setCapacity(capacity);
        }
        if (location != null && !location.trim().isEmpty()) {
            target.setLocation(location.trim());
        }
        return true;
    }

    public boolean deleteVenue(int venueId) {
        Venue target = findVenueById(venueId);
        if (target == null) {
            return false;
        }
        return venueList.remove(target);
    }

    public Venue[] getAllVenues() {
        Venue[] arr = new Venue[venueList.getSize()];
        CustomSinglyLinkedList.Node<Venue> current = venueList.getHead();
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public int getTotalVenueCapacity() {
        int total = 0;
        CustomSinglyLinkedList.Node<Venue> current = venueList.getHead();
        while (current != null) {
            total += current.data.getCapacity();
            current = current.next;
        }
        return total > 0 ? total : 150;
    }

    // --- Sessions (Custom Singly Linked List) ---
    public boolean addSession(Session session) {
        if (session == null || findSessionById(session.getSessionId()) != null) {
            return false;
        }
        sessionList.add(session);
        return true;
    }

    public Session findSessionById(int sessionId) {
        CustomSinglyLinkedList.Node<Session> current = sessionList.getHead();
        while (current != null) {
            if (current.data.getSessionId() == sessionId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateSession(int sessionId, String title, String speakerName, String specialization, String startTime, String endTime) {
        Session target = findSessionById(sessionId);
        if (target == null) {
            return false;
        }
        if (title != null && !title.trim().isEmpty()) {
            target.setTitle(title.trim());
        }
        if (startTime != null && !startTime.trim().isEmpty()) {
            target.setStartTime(startTime.trim());
        }
        if (endTime != null) {
            target.setEndTime(endTime.trim());
        }
        if (speakerName != null && !speakerName.trim().isEmpty()) {
            String[] parts = speakerName.trim().split(" ", 2);
            String first = parts[0];
            String last = parts.length > 1 ? parts[1] : "";
            String spec = (specialization != null && !specialization.trim().isEmpty()) ? specialization.trim() : "General";
            target.setPrimarySpeaker(new Speaker(sessionId, first, last, "N/A", "N/A", spec));
        }
        return true;
    }

    public boolean deleteSession(int sessionId) {
        Session target = findSessionById(sessionId);
        if (target == null) {
            return false;
        }
        return sessionList.remove(target);
    }

    public Session[] getAllSessions() {
        Session[] arr = new Session[sessionList.getSize()];
        CustomSinglyLinkedList.Node<Session> current = sessionList.getHead();
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    // --- Registrations & Tickets (Custom Singly Linked List) ---
    public int getAttendeeCountForEvent(int eventId) {
        int count = 0;
        CustomSinglyLinkedList.Node<Registration> current = registrationList.getHead();
        while (current != null) {
            Registration reg = current.data;
            if (reg.getEvent() != null && reg.getEvent().getEventId() == eventId) {
                count++;
            }
            current = current.next;
        }
        return count;
    }

    public Ticket registerAttendeeToEvent(int regId, int ticketId, String regDate, String ticketType,
                                          double ticketPrice, Attendee attendee, Event event)
            throws CapacityExceededException {
        if (event != null && event.getVenue() != null) {
            int currentCount = getAttendeeCountForEvent(event.getEventId());
            int maxCapacity = event.getVenue().getCapacity();
            if (currentCount >= maxCapacity) {
                throw new CapacityExceededException("Registration failed! Venue is at full capacity. Max capacity: " + maxCapacity);
            }
        }

        Registration newReg = new Registration(regId, regDate, "Confirmed", "Paid", attendee, event);
        registrationList.add(newReg);

        Ticket newTicket = new Ticket(ticketId, ticketType, ticketPrice, regDate, newReg);
        ticketList.add(newTicket);

        return newTicket;
    }

    public Ticket findTicketById(int ticketId) {
        CustomSinglyLinkedList.Node<Ticket> current = ticketList.getHead();
        while (current != null) {
            if (current.data.getTicketId() == ticketId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateTicket(int ticketId, String attendeeFullName, String ticketType, double price) {
        Ticket target = findTicketById(ticketId);
        if (target == null) {
            return false;
        }
        if (ticketType != null && !ticketType.trim().isEmpty()) {
            target.setTicketType(ticketType.trim());
        }
        if (price >= 0) {
            target.setPrice(price);
        }
        if (attendeeFullName != null && !attendeeFullName.trim().isEmpty()
                && target.getRegistration() != null && target.getRegistration().getAttendee() != null) {
            String[] parts = attendeeFullName.trim().split(" ", 2);
            target.getRegistration().getAttendee().setFirstname(parts[0]);
            target.getRegistration().getAttendee().setLastname(parts.length > 1 ? parts[1] : "");
        }
        return true;
    }

    public boolean deleteTicket(int ticketId) {
        Ticket target = findTicketById(ticketId);
        if (target == null) {
            return false;
        }
        if (target.getRegistration() != null) {
            registrationList.remove(target.getRegistration());
        }
        return ticketList.remove(target);
    }

    public Ticket[] getAllTickets() {
        Ticket[] arr = new Ticket[ticketList.getSize()];
        CustomSinglyLinkedList.Node<Ticket> current = ticketList.getHead();
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public int getTotalTicketCount() {
        return ticketList.getSize();
    }

    public double getTotalRevenue() {
        double sum = 0.0;
        CustomSinglyLinkedList.Node<Ticket> current = ticketList.getHead();
        while (current != null) {
            sum += current.data.getPrice();
            current = current.next;
        }
        return sum;
    }
}