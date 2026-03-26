package org.example.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.example.DTO.TaskRequestDTO;
import org.example.DTO.TaskResponseDTO;
import org.example.entity.TaskDetails;
import org.example.services.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@Validated
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    // ✅ CREATE
    @PostMapping
    public TaskResponseDTO create(@Valid @RequestBody TaskRequestDTO dto) {
        return service.createTask(dto);
    }

    // ✅ GET ALL (pagination + sorting)
    @GetMapping
    public Page<TaskResponseDTO> getAll(Pageable pageable) {
        return service.getAllTasks(pageable);
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public TaskResponseDTO getTaskById(@PathVariable int id) {
        return service.getTaskById(id);
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable int id, @Valid @RequestBody TaskRequestDTO dto) {
        return service.updateTask(id, dto);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }

    // ✅ SEARCH
    @GetMapping("/search")
    public List<TaskResponseDTO> searchByTitle(
            @RequestParam @NotBlank(message = "Search title cannot be empty") String title) {
        return service.searchByTitle(title);
    }

    // ✅ FILTER
    @GetMapping("/filter")
    public List<TaskResponseDTO> filterTasks(
            @RequestParam @Pattern(regexp = "^(?i)(LOW|MEDIUM|HIGH)$",
                    message = "Priority must be LOW, MEDIUM, or HIGH") String priority,
            @RequestParam @Pattern(regexp = "^(?i)(PENDING|STARTED|COMPLETED)$",
                    message = "Status must be PENDING, STARTED, or COMPLETED") String status) {

        TaskDetails.Priority p = TaskDetails.Priority.valueOf(priority.toUpperCase());
        TaskDetails.Status s = TaskDetails.Status.valueOf(status.toUpperCase());

        return service.getByPriorityAndStatus(p, s);
    }
}