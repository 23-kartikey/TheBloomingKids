package com.karti.the_blooming_kids.entity;

import com.karti.the_blooming_kids.enums.Grade;
import com.karti.the_blooming_kids.enums.House;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long admissionNumber;
    private String name;
    private int rollNo;
    private Grade standard;
    private House house;
    private String Email;
    private String description;
//    Attendance
    private String fathersName;
    private String mothersName;
    @Pattern(
            regexp = "^[0-9]{10}",
            message = "Invalid Father's Phone number"
    )
    private String fathersPhoneNo;
    @Pattern(
            regexp = "^[1-9][0-9]{9}",
            message = "Invalid Mother's Phone number"
    )
    private String mothersPhoneNo;
    @Pattern(
            regexp = "^[0-9]{10}",
            message = "Invalid Phone number"
    )
    private String phoneNo;

    private String address;
}
