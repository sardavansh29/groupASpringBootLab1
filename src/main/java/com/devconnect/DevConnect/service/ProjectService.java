package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.ProjectPatchDTO;
import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import java.util.List;
import java.util.Optional;

public interface ProjectService {
    List<ProjectResponseDTO> getAllProjects();
    Optional<ProjectResponseDTO> getProjectById(Long id);
    List<ProjectResponseDTO> getProjectsBySkill(String skill);
    List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId);
    ProjectResponseDTO createProject(ProjectRequestDTO request);
    Optional<ProjectResponseDTO> replaceProject(Long id, ProjectRequestDTO request);
    Optional<ProjectResponseDTO> patchProject(Long id, ProjectPatchDTO request);
}
