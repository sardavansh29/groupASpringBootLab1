package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.ProjectPatchDTO;
import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
    private final ProjectService projectService;
    public ProjectController(ProjectService projectService) { this.projectService = projectService; }
    @GetMapping
    public List<ProjectResponseDTO> getAllProjects() { return projectService.getAllProjects(); }
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/search")
    public List<ProjectResponseDTO> getProjectsBySkill(@RequestParam String skill) { return projectService.getProjectsBySkill(skill); }
    @GetMapping("/developers/{id}")
    public List<ProjectResponseDTO> getProjectsByDeveloperId(@PathVariable Long id) { return projectService.getProjectsByDeveloperId(id); }
    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(@RequestBody ProjectRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> replaceProject(@PathVariable Long id, @RequestBody ProjectRequestDTO request) {
        return projectService.replaceProject(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> patchProject(@PathVariable Long id, @RequestBody ProjectPatchDTO request) {
        return projectService.patchProject(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
