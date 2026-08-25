package com.sai.tasktracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sai.tasktracker.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // JpaRepository<Task, Long> -->  it  will give the direct acess to database like getall ,find,delete...
    
}