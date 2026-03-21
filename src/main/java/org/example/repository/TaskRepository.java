package org.example.repository;

import org.example.entity.TaskDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskDetails, Integer> {
    List<TaskDetails> findByTitleContainingIgnoreCase(String title);
    List<TaskDetails> findByPriorityAndStatus(TaskDetails.Priority priority, TaskDetails.Status status);
}
