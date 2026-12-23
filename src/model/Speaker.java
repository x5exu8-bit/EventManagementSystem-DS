/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public class Speaker extends Person{
    
    
    private String specialization;
    
    public Speaker() {
        super();
    }
    
    public Speaker(int id, String firstName, String lastName, String phoneNumber, String email, String specialization) {
        super(id, firstName, lastName, phoneNumber, email);
        this.specialization = specialization;
    }
    
    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    @Override
    public String displayDetails() {
        return "Speaker Details \n"+
        "ID:" +getId()+"\n"+
        "Name:" + getFullName()+"\n"+
        " Phone:" + getPhonenumber()+"\n"+
        " Email:" + getEmail()+"\n"+
        "Specialization: " + getSpecialization();
        
    }
    
}
