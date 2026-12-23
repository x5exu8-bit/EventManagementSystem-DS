/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public class Attendee extends Person {
    private String profession;

    public Attendee() {
        super();
    }
    
    public Attendee(int id, String firstName, String lastName, String phoneNumber, String email, String profession) {
    
    super(id, firstName, lastName, phoneNumber, email);
        this.profession = profession;
    }
    
    public String getProfession() {
        return profession;
    }
    
    public void setProfession(String profession) {
        this.profession = profession;
    }
    
    @Override
    public String displayDetails() {
        return" Attendee Details \n"+
        "ID: " + getId()+"\n"+
        "Name:" + getFullName()+"\n"+
        "Phone: " + getPhonenumber()+"\n"+
        "Email: " + getEmail()+"\n"+
        "Profession: " + getProfession();
                
    }
    
}
