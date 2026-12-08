package com.karti.the_blooming_kids.repository;

import com.karti.the_blooming_kids.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
