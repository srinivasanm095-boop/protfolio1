package com.portfolio.service;

import com.portfolio.dto.*;
import com.portfolio.entity.*;
import com.portfolio.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ProjectService extends CrudService<Project, ProjectDto> {
    public ProjectService(ProjectRepository r) { super(r); }
    protected Project newEntity() { return new Project(); }
    protected void apply(ProjectDto d, Project e) {
        e.title = d.title(); e.description = d.description(); e.technologies = d.technologies();
        e.imageUrl = d.imageUrl(); e.githubUrl = d.githubUrl(); e.liveUrl = d.liveUrl();
    }
    protected ProjectDto toDto(Project e) {
        return new ProjectDto(e.id, e.title, e.description, e.technologies, e.imageUrl, e.githubUrl, e.liveUrl);
    }
}
