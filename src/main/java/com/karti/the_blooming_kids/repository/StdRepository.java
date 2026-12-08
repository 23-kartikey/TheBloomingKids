package com.karti.the_blooming_kids.repository;

import com.karti.the_blooming_kids.entity.ClassId;
import com.karti.the_blooming_kids.entity.Std;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StdRepository extends JpaRepository<Std, ClassId> {
}
