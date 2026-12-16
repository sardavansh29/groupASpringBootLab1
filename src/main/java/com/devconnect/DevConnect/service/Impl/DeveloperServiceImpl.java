package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.DeveloperPatchDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;
    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream().map(DeveloperResponseDTO::from).toList();
    }
    public Optional<DeveloperResponseDTO> getDeveloperById(Long id) {
        return developerRepository.findById(id).map(DeveloperResponseDTO::from);
    }
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.findBySkill(skill).stream().map(DeveloperResponseDTO::from).toList();
    }
    public DeveloperResponseDTO createDeveloper(DeveloperRequestDTO request) {
        if (developerRepository.existsByEmail(request.getEmail()) || developerRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email or phone number already exists");
        }
        Developer developer = new Developer();
        applyFullRequest(developer, request);
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }
    public Optional<DeveloperResponseDTO> replaceDeveloper(Long id, DeveloperRequestDTO request) {
        Optional<Developer> developer = developerRepository.findById(id);
        if (developer.isEmpty()) return Optional.empty();
        checkDuplicates(id, request.getEmail(), request.getPhoneNumber());
        applyFullRequest(developer.get(), request);
        return Optional.of(DeveloperResponseDTO.from(developerRepository.save(developer.get())));
    }
    public Optional<DeveloperResponseDTO> patchDeveloper(Long id, DeveloperPatchDTO request) {
        Optional<Developer> developer = developerRepository.findById(id);
        if (developer.isEmpty()) return Optional.empty();
        Developer item = developer.get();
        if (request.getEmail() != null || request.getPhoneNumber() != null) {
            checkDuplicates(id, request.getEmail() == null ? item.getEmail() : request.getEmail(), request.getPhoneNumber() == null ? item.getPhoneNumber() : request.getPhoneNumber());
        }
        if (request.getName() != null) item.setName(request.getName());
        if (request.getEmail() != null) item.setEmail(request.getEmail());
        if (request.getPhoneNumber() != null) item.setPhoneNumber(request.getPhoneNumber());
        if (request.getBio() != null) item.setBio(request.getBio());
        if (request.getGithubUrl() != null) item.setGitHubURL(request.getGithubUrl());
        if (request.getLinkedinUrl() != null) item.setLinkedInURL(request.getLinkedinUrl());
        if (request.getYearsOfExperience() != null) item.setYearsOfExperience(request.getYearsOfExperience());
        if (request.getSkillIds() != null) item.setSkills(findSkills(request.getSkillIds()));
        return Optional.of(DeveloperResponseDTO.from(developerRepository.save(item)));
    }
    private void applyFullRequest(Developer developer, DeveloperRequestDTO request) {
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setGitHubURL(request.getGithubUrl());
        developer.setLinkedInURL(request.getLinkedinUrl());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setSkills(findSkills(request.getSkillIds()));
    }
    private void checkDuplicates(Long id, String email, String phoneNumber) {
        if (developerRepository.existsByEmailAndDeveloperIdNot(email, id) || developerRepository.existsByPhoneNumberAndDeveloperIdNot(phoneNumber, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email or phone number already exists");
        }
    }
    private List<Skill> findSkills(List<Long> skillIds) {
        List<Long> ids = skillIds == null ? List.of() : skillIds.stream().distinct().toList();
        List<Skill> skills = skillRepository.findAllById(ids);
        if (skills.size() != ids.size()) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Skill not found");
        return skills;
    }
}
