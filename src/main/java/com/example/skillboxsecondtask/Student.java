package com.example.skillboxsecondtask;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Getter
@Setter
public class Student {

    private String id;

    private String firstName;

    private String lastName;

    private int age;

    public Student(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.id = UUID.randomUUID().toString();
    }

    @Override
    public String toString() {
        return "«" + id + " | " + firstName + " | " + lastName + " | " + age + "»";
    }
}
