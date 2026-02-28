package com.isaactreinos.api.repository;

import com.isaactreinos.api.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByClassEntityIdAndActiveTrue(Long classId);
    List<Schedule> findByClassEntityIdAndDayOfWeekAndActiveTrue(Long classId, DayOfWeek dayOfWeek);
}
