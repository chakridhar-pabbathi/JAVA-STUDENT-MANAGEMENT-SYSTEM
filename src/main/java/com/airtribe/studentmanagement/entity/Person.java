package com.airtribe.studentmanagement.entity;

import java.io.Serializable;

/**
 * Base class demonstrating inheritance and encapsulation
 * Represents a Person with basic attributes
 */
public class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    // Private attributes demonstrating encapsulation
    private String name;
    private int age;
    private String email;

    // Static variable to track total persons created
    private static int totalPersons = 0;

    // Default constructor
    public Person() {
        totalPersons++;
    }

    // Parameterized constructor
    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
        totalPersons++;
    }

    // Copy constructor
    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
        this.email = other.email;
        totalPersons++;
    }

    // Getter methods (public access)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    // Static method to access static variable
    public static int getTotalPersons() {
        return totalPersons;
    }

    // Setter methods (public access with validation)
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age > 0 && age < 150) {
            this.age = age;
        }
    }

    public void setEmail(String email) {
        if (email != null && email.contains("@")) {
            this.email = email;
        }
    }

    // Method to be overridden in subclasses (demonstrating polymorphism)
    public void displayInfo() {
        System.out.println("Person Information:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + ", email='" + email + "'}";
    }
}
