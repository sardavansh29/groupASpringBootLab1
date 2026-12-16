package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.developer.DeveloperPatchDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import java.util.List;
import java.util.Optional;

public interface DeveloperService {
    List<DeveloperResponseDTO> getAllDevelopers();
    Optional<DeveloperResponseDTO> getDeveloperById(Long id);
    List<DeveloperResponseDTO> getDevelopersBySkill(String skill);
    DeveloperResponseDTO createDeveloper(DeveloperRequestDTO request);
    Optional<DeveloperResponseDTO> replaceDeveloper(Long id, DeveloperRequestDTO request);
    Optional<DeveloperResponseDTO> patchDeveloper(Long id, DeveloperPatchDTO request);
}
