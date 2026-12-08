package com.karti.the_blooming_kids.entity;

import com.karti.the_blooming_kids.enums.Grade;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.time.Year;
import java.util.Objects;

public class ClassId implements Serializable {

    private Year year;
    private Grade grade;

    public ClassId(){}

    public ClassId(int year, Grade grade){
        this.year = Year.of(year);
        this.grade = grade;
    }

    public ClassId(Year year, Grade grade){
        this.year = year;
        this.grade = grade;
    }

    public Year getYear() {
        return year;
    }

    public Grade getGrade() {
        return grade;
    }

    @Override
    public boolean equals(Object o){
        if(o == this) return true;

        if(o == null || o.getClass()!=getClass()) return false;
        ClassId classId = (ClassId) o;

        if(!classId.getYear().equals(year) || !classId.getGrade().equals(grade)) return false;
        else return true;
    }

    @Override
    public int hashCode(){
        return Objects.hash(year, grade);
    }

}
