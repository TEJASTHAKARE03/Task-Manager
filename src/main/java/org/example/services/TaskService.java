package org.example.services;

import org.example.DTO.TaskRequestDTO;
import org.example.DTO.TaskResponseDTO;
import org.example.entity.TaskDetails;
import org.example.mapper.TaskMapper;
import org.example.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        TaskDetails task = TaskMapper.toEntity(dto);
        TaskDetails saved = repo.save(task);
        return TaskMapper.toDTO(saved);
    }

    public List<TaskResponseDTO> getAllTasks() {
        return repo.findAll()
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TaskResponseDTO getTaskById(int id) {
        TaskDetails task = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        return TaskMapper.toDTO(task);
    }

    public TaskResponseDTO updateTask(int id, TaskRequestDTO dto) {
        TaskDetails existingTask = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        // Update fields from DTO
        existingTask.setTitle(dto.getTitle());
        existingTask.setDescription(dto.getDescription());
        existingTask.setDeadline(dto.getDeadline());
        existingTask.setPriority(dto.getPriority());
        existingTask.setStatus(dto.getStatus());

        TaskDetails updatedTask = repo.save(existingTask);
        return TaskMapper.toDTO(updatedTask);
    }

    public List<TaskResponseDTO> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void delete(int id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        repo.deleteById(id);
    }

    public List<TaskResponseDTO> getByPriorityAndStatus(TaskDetails.Priority priority, TaskDetails.Status status) {
        return repo.findByPriorityAndStatus(priority, status)
                .stream()
                .map(TaskMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Page<TaskResponseDTO> getAllTasks(Pageable pageable) {
        return repo.findAll(pageable)
                .map(TaskMapper::toDTO);
    }
}