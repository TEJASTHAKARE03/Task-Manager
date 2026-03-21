package org.example.mapper;

import org.example.DTO.TaskRequestDTO;
import org.example.DTO.TaskResponseDTO;
import org.example.entity.TaskDetails;

public final class TaskMapper {

    private TaskMapper() {} // prevent object creation

    // DTO → Entity
    public static TaskDetails toEntity(TaskRequestDTO dto) {
        TaskDetails task = new TaskDetails();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDeadline(dto.getDeadline());

        task.setPriority(dto.getPriority()); // uses your string setter
        task.setStatus(dto.getStatus());

        return task;
    }

    // Entity → DTO
    public static TaskResponseDTO toDTO(TaskDetails task) {
        TaskResponseDTO dto = new TaskResponseDTO();

        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setDeadline(task.getDeadline());
        dto.setCreatedAt(task.getCreatedAt());

        dto.setPriority(task.getPriority().name());
        dto.setStatus(task.getStatus().name());

        return dto;
    }
}