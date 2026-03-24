package com.portfolio.backend.service;

import com.portfolio.backend.model.Project;
import com.portfolio.backend.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * ProjectService - Business logic layer.
 *
 * @Service marks this as a Spring-managed service component.
 * @RequiredArgsConstructor generates constructor for final fields (used for DI).
 * @Slf4j gives us a 'log' object for logging (log.info, log.debug, log.error).
 *
 * Key rule: Controller should NEVER talk to Repository directly.
 * Controller → Service → Repository (always this direction).
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProjectService {

    // Dependency Injection - Spring automatically injects this
    private final ProjectRepository projectRepository;

    /**
     * Get all projects.
     * Business rule: Log every access for monitoring.
     */
    public List<Project> getAllProjects() {
        log.info("Fetching all projects");
        return projectRepository.findAll();
    }

    /**
     * Get a single project by ID.
     * Business rule: Return Optional so controller can handle not-found case.
     */
    public Optional<Project> getProjectById(Long id) {
        log.info("Fetching project with id: {}", id);
        return projectRepository.findById(id);
    }

    /**
     * Create a new project.
     * Business rule: Title cannot be blank (extra layer of validation).
     */
    public Project createProject(Project project) {
        log.info("Creating new project: {}", project.getTitle());

        if (project.getTitle() == null || project.getTitle().isBlank()) {
            throw new IllegalArgumentException("Project title cannot be blank");
        }

        return projectRepository.save(project);
    }

    /**
     * Update an existing project.
     */
    public Optional<Project> updateProject(Long id, Project project) {
        log.info("Updating project with id: {}", id);
        return projectRepository.update(id, project);
    }

    /**
     * Delete a project by ID.
     */
    public boolean deleteProject(Long id) {
        log.info("Deleting project with id: {}", id);
        return projectRepository.deleteById(id);
    }

    /**
     * Get only featured projects.
     * Business rule: Filter happens in service, not controller.
     */
    public List<Project> getFeaturedProjects() {
        log.info("Fetching featured projects");
        return projectRepository.findAll()
                .stream()
                .filter(Project::isFeatured)
                .toList();
    }
}