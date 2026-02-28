package com.isaactreinos.api.repository;

import com.isaactreinos.api.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByClassEntityIdAndActiveTrue(Long classId);
}
