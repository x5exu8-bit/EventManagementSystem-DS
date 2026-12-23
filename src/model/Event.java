package model;

import datastructure.CustomSinglyLinkedList;

public class Event {

    private int eventId;
    private String title;
    private String category;
    private String startDate;
    private String endDate;

    private Venue venue;
    private CustomSinglyLinkedList<Session> sessions;

    public Event() {
        this.sessions = new CustomSinglyLinkedList<>();
    }

    public Event(int eventId, String title, String category, String startDate, String endDate, Venue venue) {
        this.eventId = eventId;
        this.title = title;
        this.category = category;
        this.startDate = startDate;
        this.endDate = endDate;
        this.venue = venue;
        this.sessions = new CustomSinglyLinkedList<>();
    }

    public void addSession(Session session) {
        if (session != null) {
            sessions.add(session);
        }
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Venue getVenue() {
        return venue;
    }

    public void setVenue(Venue venue) {
        this.venue = venue;
    }

    public CustomSinglyLinkedList<Session> getSessions() {
        return sessions;
    }

    public void displayEventDetails() {
        System.out.println("Event: " + title + " [" + category + "]");
        System.out.println("Duration: From " + startDate + " to " + endDate);
        if (venue != null) {
            System.out.print("Venue: ");
            venue.displayVenueInfo();
        }
        System.out.println("Sessions Schedule:");
        if (sessions.isEmpty()) {
            System.out.println("No sessions scheduled yet.");
        } else {
            CustomSinglyLinkedList.Node<Session> current = sessions.getHead();
            while (current != null) {
                current.data.displaySessionDetails();
                current = current.next;
            }
        }
    }
}