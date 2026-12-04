package com.thenot.taskmanager.service;

import com.thenot.taskmanager.dto.CreateTaskRequest;
import com.thenot.taskmanager.dto.TaskResponse;
import com.thenot.taskmanager.entity.Project;
import com.thenot.taskmanager.entity.Task;
import com.thenot.taskmanager.entity.TaskPriority;
import com.thenot.taskmanager.entity.TaskStatus;
import com.thenot.taskmanager.repository.ProjectRepository;
import com.thenot.taskmanager.repository.TaskRepository;
import com.thenot.taskmanager.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    @Mock
    private TaskRepository taskRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void getTaskById_ShouldReturnTask_WhenExists() {
        Project project = new Project();
        project.setName("Projet Test");

        Task task = new Task();
        task.setId(1L);
        task.setTitle("Tâche Test");
        task.setProject(project);
        task.setStatus(TaskStatus.TODO);
        task.setPriority(TaskPriority.HIGH);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        TaskResponse response = taskService.getTaskById(1L);

        assertNotNull(response);
        assertEquals("Tâche Test", response.getTitle());
        assertEquals("Projet Test", response.getProjectName());
        verify(taskRepository, times(1)).findById(1L);
    }

    @Test
    void createTask_ShouldThrowException_WhenProjectNotFound() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setProjectId(99L);

        when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
           taskService.createTask(request);
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        assertTrue(exception.getReason().contains("Projet introuvable"));
    }

    @Test
    void deleteTask_ShouldThrowException_WhenNotFound() {
        when(taskRepository.existsById(99L)).thenReturn(false);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            taskService.deleteTask(99L);
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(taskRepository, never()).deleteById(anyLong());
    }
}