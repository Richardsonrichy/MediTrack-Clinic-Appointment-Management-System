package com.airtribe.meditrack.entity;

/**
 * Abstract base class representing a common person
 * in the MediTrack system.
 */
public abstract class Person {

    // Encapsulated fields
    protected int id;
    protected String name;
    protected String phone;

    // Default constructor (needed for flexibility)
    public Person() {
    }

    // Parameterized constructor
    public Person(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // Getters and setters (encapsulation)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Abstract method to demonstrate abstraction
    public abstract String getRole();
}


