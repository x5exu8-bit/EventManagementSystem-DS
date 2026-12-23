/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public class Venue {
    
    private int venueId;
    private String name;
    private int capacity;
    private String location;

    public Venue() {
    }
    
    public Venue(int venueId, String name, int capacity, String location) {
        this.venueId = venueId;
        this.name = name;
        this.capacity = capacity;
        this.location = location;
    }
    
    public int getVenueId() {
        return venueId;
    }

    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void displayVenueInfo() {
        System.out.println("Venue: " + name + " | Location: " + location + " | Capacity: " + capacity + " seats");
    }
}
