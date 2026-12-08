package com.karti.the_blooming_kids.entity;

import com.karti.the_blooming_kids.enums.Grade;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Year;
import java.util.Date;
import java.util.List;

@Entity
@IdClass(ClassId.class)
@Data
public class Std{

    @Id
    private Grade grade;

    @Id
    private Year year;

    @OneToMany(mappedBy = "std", cascade = CascadeType.PERSIST)
    private List<Student> students;
    
}
