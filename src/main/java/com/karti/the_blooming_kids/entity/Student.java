package com.karti.the_blooming_kids.entity;

import com.karti.the_blooming_kids.enums.Grade;
import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;

import java.time.Year;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer admissionNumber;
    private String name;
    private int rollNo;
//    private Grade grade;
//    private Year year;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "grade", referencedColumnName = "grade"),
            @JoinColumn(name = "year", referencedColumnName = "year")}
    )
    private Std std;

//    private House house;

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
