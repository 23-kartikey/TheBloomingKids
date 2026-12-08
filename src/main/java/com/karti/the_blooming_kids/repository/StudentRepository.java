package com.karti.the_blooming_kids.repository;

import com.karti.the_blooming_kids.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
