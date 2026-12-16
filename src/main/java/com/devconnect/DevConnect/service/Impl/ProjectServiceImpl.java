package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.ProjectPatchDTO;
import com.devconnect.DevConnect.dto.project.ProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;
    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponseDTO::from).toList();
    }
    public Optional<ProjectResponseDTO> getProjectById(Long id) {
        return projectRepository.findById(id).map(ProjectResponseDTO::from);
    }
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findBySkill(skill).stream().map(ProjectResponseDTO::from).toList();
    }
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId) {
        if (!developerRepository.existsById(developerId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found");
        }
        return projectRepository.findByOwnerDeveloperId(developerId).stream().map(ProjectResponseDTO::from).toList();
    }
    public ProjectResponseDTO createProject(ProjectRequestDTO request) {
        Project project = new Project();
        applyFullRequest(project, request);
        return ProjectResponseDTO.from(projectRepository.save(project));
    }
    public Optional<ProjectResponseDTO> replaceProject(Long id, ProjectRequestDTO request) {
        Optional<Project> project = projectRepository.findById(id);
        if (project.isEmpty()) return Optional.empty();
        applyFullRequest(project.get(), request);
        return Optional.of(ProjectResponseDTO.from(projectRepository.save(project.get())));
    }
    public Optional<ProjectResponseDTO> patchProject(Long id, ProjectPatchDTO request) {
        Optional<Project> project = projectRepository.findById(id);
        if (project.isEmpty()) return Optional.empty();
        Project item = project.get();
        if (request.getProjectTitle() != null) item.setProjectTitle(request.getProjectTitle());
        if (request.getDescription() != null) item.setDescription(request.getDescription());
        if (request.getOwnerId() != null) item.setOwner(findDeveloper(request.getOwnerId()));
        if (request.getGithubUrl() != null) item.setGithubUrl(request.getGithubUrl());
        if (request.getTechStackIds() != null) item.setTechStack(findSkills(request.getTechStackIds()));
        return Optional.of(ProjectResponseDTO.from(projectRepository.save(item)));
    }
    private void applyFullRequest(Project project, ProjectRequestDTO request) {
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setOwner(findDeveloper(request.getOwnerId()));
        project.setGithubUrl(request.getGithubUrl());
        project.setTechStack(findSkills(request.getTechStackIds()));
    }
    private Developer findDeveloper(Long id) {
        if (id == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Owner id is required");
        return developerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Developer not found"));
    }
    private List<Skill> findSkills(List<Long> skillIds) {
        List<Long> ids = skillIds == null ? List.of() : skillIds.stream().distinct().toList();
        List<Skill> skills = skillRepository.findAllById(ids);
        if (skills.size() != ids.size()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Skill not found");
        return skills;
    }
}
