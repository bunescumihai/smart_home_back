package com.example.demo.repository;

import com.example.demo.model.AutomationRoutine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutomationRoutineRepository extends JpaRepository<AutomationRoutine, Long> {

    List<AutomationRoutine> findByEnabled(boolean enabled);

    AutomationRoutine findByName(String name);
}

