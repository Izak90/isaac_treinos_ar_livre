package com.isaactreinos.api.repository;

import com.isaactreinos.api.model.Class;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassRepository extends JpaRepository<Class, Long> {
    List<Class> findByActiveTrue();

    @Query("SELECT c FROM Class c WHERE c.active = true AND SIZE(c.students) < c.maxStudents")
    List<Class> findAvailableClasses();
}
