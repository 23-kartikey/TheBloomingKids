package com.karti.the_blooming_kids.enums;

public enum Grade {
    FIRST(1), SECOND(2), THIRD(3), FOURTH(4), FIFTH(5);

    private final int grade;

    Grade(int grade){
        this.grade = grade;
    }

    public int getGrade(){
        return grade;
    }
    
}
