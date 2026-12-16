package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.model.Developer;
import java.time.LocalDateTime;
import java.util.List;

public class DeveloperResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private String githubUrl;
    private String linkedinUrl;
    private Double yearsOfExperience;
    private List<String> skills;
    private int activeProjectCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public static DeveloperResponseDTO from(Developer developer) {
        DeveloperResponseDTO response = new DeveloperResponseDTO();
        response.id = developer.getDeveloperId();
        response.name = developer.getName();
        response.email = developer.getEmail();
        response.phoneNumber = developer.getPhoneNumber();
        response.bio = developer.getBio();
        response.githubUrl = developer.getGitHubURL();
        response.linkedinUrl = developer.getLinkedInURL();
        response.yearsOfExperience = developer.getYearsOfExperience();
        response.skills = developer.getSkills().stream().map(skill -> skill.getName()).toList();
        response.activeProjectCount = developer.getProjectsOwned().size();
        response.createdAt = developer.getCreatedAt();
        response.updatedAt = developer.getUpdatedAt();
        return response;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getBio() { return bio; }
    public String getGithubUrl() { return githubUrl; }
    public String getLinkedinUrl() { return linkedinUrl; }
    public Double getYearsOfExperience() { return yearsOfExperience; }
    public List<String> getSkills() { return skills; }
    public int getActiveProjectCount() { return activeProjectCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
