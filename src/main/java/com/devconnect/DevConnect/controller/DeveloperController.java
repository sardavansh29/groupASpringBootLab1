package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.developer.DeveloperPatchDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {
    private final DeveloperService developerService;
    public DeveloperController(DeveloperService developerService) { this.developerService = developerService; }
    @GetMapping
    public List<DeveloperResponseDTO> getAllDevelopers() { return developerService.getAllDevelopers(); }
    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> getDeveloperById(@PathVariable Long id) {
        return developerService.getDeveloperById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/search")
    public List<DeveloperResponseDTO> getDevelopersBySkill(@RequestParam String skill) { return developerService.getDevelopersBySkill(skill); }
    @PostMapping
    public ResponseEntity<DeveloperResponseDTO> createDeveloper(@RequestBody DeveloperRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(developerService.createDeveloper(request));
    }
    @PutMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> replaceDeveloper(@PathVariable Long id, @RequestBody DeveloperRequestDTO request) {
        return developerService.replaceDeveloper(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PatchMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> patchDeveloper(@PathVariable Long id, @RequestBody DeveloperPatchDTO request) {
        return developerService.patchDeveloper(id, request).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
