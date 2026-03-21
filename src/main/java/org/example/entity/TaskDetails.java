package org.example.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Entity
//@Table(name = "task_details")
public class TaskDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String title;
    private String description;
    private LocalDate deadline;
    private LocalDateTime createdAt;
    
    public enum Priority {
        LOW, HIGH, MEDIUM
    }
    
    @Enumerated(EnumType.STRING)
    private Priority priority;
    
    public enum Status {
        PENDING, STARTED, COMPLETED
    }
    
    @Enumerated(EnumType.STRING)
    private Status status;
    
    // Constructors, getters, and setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Status getStatus() {
        return status;
    }
    
    public void setStatus(Status status) {
        this.status = status;
    }
    
    // Case-insensitive setter for status from string
    public void setStatus(String statusStr) {
        if (statusStr != null) {
            try {
                this.status = Status.valueOf(statusStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid status: " + statusStr + 
                    ". Valid values are: PENDING, STARTED, COMPLETED");
            }
        }
    }
    
    public Priority getPriority() {
        return priority;
    }
    
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
    
    // Case-insensitive setter for priority from string
    public void setPriority(String priorityStr) {
        if (priorityStr != null) {
            try {
                this.priority = Priority.valueOf(priorityStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid priority: " + priorityStr + 
                    ". Valid values are: LOW, HIGH, MEDIUM");
            }
        }
    }
    
    public LocalDate getDeadline() {
        return deadline;
    }
    
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}