/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

public class Ticket {

    private int ticketId;
    private String ticketType; 
    private double price;
    private String issueDate;

    
    private Registration registration;

    
    public Ticket() {
    }

    
    public Ticket(int ticketId, String ticketType, double price, String issueDate, Registration registration) {
        this.ticketId = ticketId;
        this.ticketType = ticketType;
        this.price = price;
        this.issueDate = issueDate;
        this.registration = registration;
    }

    
    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketType() {
        return ticketType;
    }

    public void setTicketType(String ticketType) {
        this.ticketType = ticketType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Warning: Ticket price cannot be negative!");
        }
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public Registration getRegistration() {
        return registration;
    }

    public void setRegistration(Registration registration) {
        this.registration = registration;
    }

    
    public void printTicket() {
        System.out.println("Event Attendance Ticket            ");
        System.out.println("Ticket ID:" + ticketId);
        System.out.println("Ticket Type: " + ticketType);
        System.out.println(" Price:" + price + " $");
        System.out.println("Issue Date:" + issueDate);
        if (registration != null) {
            if (registration.getAttendee() != null) {
                System.out.println("Attendee:" + registration.getAttendee().getFullName());
            }
            if (registration.getEvent() != null) {
                System.out.println("Event:" + registration.getEvent().getTitle());
                if (registration.getEvent().getVenue() != null) {
                    System.out.println(" Venue:" + registration.getEvent().getVenue().getName());
                }
            }
        }
    }
}