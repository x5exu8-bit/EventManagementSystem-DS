/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

public class Registration {

    
    private int registrationId;
    private String regDate;
    private String status;         
    private String paymentStatus;  

   
    private Attendee attendee;
    private Event event;

    
    public Registration() {
    }

    
    public Registration(int registrationId, String regDate, String status, String paymentStatus, Attendee attendee, Event event) {
        this.registrationId = registrationId;
        this.regDate = regDate;
        this.status = status;
        this.paymentStatus = paymentStatus;
        this.attendee = attendee;
        this.event = event;
    }

    
    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public String getRegDate() {
        return regDate;
    }

    public void setRegDate(String regDate) {
        this.regDate = regDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Attendee getAttendee() {
        return attendee;
    }

    public void setAttendee(Attendee attendee) {
        this.attendee = attendee;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    
    public void displayRegistrationDetails() {
        System.out.println("Registration Details #[" + registrationId + "] ");
        System.out.println("Registration Date: " + regDate);
        System.out.println("Booking Status: " + status + " | Payment Status:" + paymentStatus);
        if (attendee != null) {
            System.out.println("Attendee Name: " + attendee.getFullName() + " (" + attendee.getEmail() + ")");
        }
        if (event != null) {
            System.out.println("Registered Event: " + event.getTitle());
        }
        
    }
}


