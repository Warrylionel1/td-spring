package com.example.tdspring.model;

public class Student {
    private String firstName;
    private String lastName;
    private String reference;

    public Student(String firstName, String lastName, String reference) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.reference = reference;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}
