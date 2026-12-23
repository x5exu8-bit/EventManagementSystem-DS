/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public abstract class Person {
    protected int id;
    protected String firstname;
    protected String lastname;
    protected String phonenumber;
    protected String email ;
    
    public Person(){}
    public Person(int id,String firstname, String lastname,String phonenumber,String email ){
    
        this.id=id;
        this. firstname=firstname;
        this.lastname=lastname;
        this.phonenumber=phonenumber;
        this. email= email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public String getEmail() {
        return email;
    }
    
    public String getFullName(){
        return firstname +" "+lastname;
    }
    public abstract String displayDetails();
}
