package com.thenot.taskmanager.service;

import com.thenot.taskmanager.dto.CreateProjectRequest;
import com.thenot.taskmanager.dto.ProjectResponse;
import com.thenot.taskmanager.entity.Project;
import com.thenot.taskmanager.entity.User;
import com.thenot.taskmanager.repository.ProjectRepository;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {
    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ProjectService projectService;

    // --- TEST 1 : getProjectById (Succès) ---
    @Test
    void getProjectById_ShouldReturnProject_WhenExists() {
        // Arrange (Préparer les données)
        User owner = new User();
        owner.setUsername("micka");

        Project project = new Project();
        project.setId(1L);
        project.setName("Test");
        project.setOwner(owner);

        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

        // Act (Exécuter la méthode
        ProjectResponse response = projectService.getProjectById(1L);

        // Assert (Vérifier les résultats)
        assertNotNull(response);
        assertEquals("Test", response.getName());
        assertEquals("micka", response.getOwnerUsername());
        verify(projectRepository, times(1)).findById(1L);
    }

    // --- TEST 2 : getProjectById (Échec - 404) ---
    @Test
    void getProjectById_ShouldThrowException_WhenNotFound() {
        // Arrange
        when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            projectService.getProjectById(99L);
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        assertTrue(exception.getReason().contains("Projet introuvable"));
    }

    // --- TEST 3 : createProject (Succès avec création d'utilisateur) ---
    @Test
    void createProject_ShouldCreateUserIfNotExists_AndSaveProject() {
        // Arrange
        CreateProjectRequest request = new CreateProjectRequest();
        request.setName("Nouveau Projet");
        request.setDescription("Description");

        // On simule que l'utilisateur n'existe pas
        when(userRepository.findByUsername("nouveauUser")).thenReturn(Optional.empty());

        User newUser = new User();
        newUser.setUsername("nouveauUser");
        when(userRepository.save(any(User.class))).thenReturn(newUser);

        Project savedProject = new Project();
        savedProject.setId(1L);
        savedProject.setName("Nouveau Projet");
        savedProject.setOwner(newUser);
        when(projectRepository.save(any(Project.class))).thenReturn(savedProject);

        // Act
        ProjectResponse response = projectService.createProject(request, "nouveauUser");

        // Assert
        assertNotNull(response);
        assertEquals("Nouveau Projet", response.getName());
        assertEquals("nouveauUser", response.getOwnerUsername());

        verify(userRepository, times(1)).save(any(User.class));
        verify(projectRepository, times(1)).save(any(Project.class));
    }

    // --- TEST 4 : deleteProject (Échec - 404) ---
    @Test
    void deleteProject_ShouldThrowException_WhenNotFound() {
        // Arrange
        when(projectRepository.existsById(99L)).thenReturn(false);

        // Act & Assert
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            projectService.deleteProject(99L);
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(projectRepository, never()).deleteById(anyLong());
    }
}