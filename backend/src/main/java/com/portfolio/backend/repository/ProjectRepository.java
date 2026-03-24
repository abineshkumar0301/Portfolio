package com.portfolio.backend.repository;

import org.springframework.stereotype.Repository;
import com.portfolio.backend.model.Project;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProjectRepository {
    private final AtomicLong idCounter = new AtomicLong(1);
    private final List<Project> projects = new ArrayList<>();

    public ProjectRepository(){
        projects.add(new Project(
                idCounter.getAndIncrement(),
                "Portfolio Backend",
                "A REST API backend built with Spring Boot",
                "Spring Boot, PostgreSQL, JWT",
                "https://github.com/yourname/portfolio-backend",
                "https://yourapi.com",
                true
        ));
        projects.add(new Project(
                idCounter.getAndIncrement(),
                "E-Commerce App",
                "Full stack shopping application",
                "React, Node.js, MongoDB",
                "https://github.com/yourname/ecommerce",
                "https://myshop.com",
                false
        ));
    }

    public List<Project> findAll(){
        return new ArrayList<>(projects);
    }

    public Optional<Project> findById(Long id){
        return projects.stream().filter(project -> project.getId().equals(id)).findFirst();
    }

    public Project save(Project project){
        project.setId(idCounter.getAndIncrement());
        projects.add(project);

        return project;
    }

    public Optional<Project> update(Long id, Project updatedProject){
        Optional<Project> optional = findById(id);

        if(optional.isEmpty()) return Optional.empty();

        Project existingProject = optional.get();
        
        existingProject.setTitle(updatedProject.getTitle());
        existingProject.setDescription(updatedProject.getDescription());
        existingProject.setFeatured(updatedProject.isFeatured());
        existingProject.setGithubUrl(updatedProject.getGithubUrl());
        existingProject.setLiveUrl(updatedProject.getLiveUrl());
        existingProject.setTechStack(updatedProject.getTechStack());

        return Optional.of(existingProject);
    }

    public boolean deleteById(Long id){
        return projects.removeIf(project -> project.getId().equals(id));
    }

}
