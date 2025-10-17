package com.portfolio.backend.model;

public class Project {
    private Long id;
    private String title;
    private String description;
    private String[] technologies;
    private String githubUrl;
    private String liveDemoUrl;

    // Constructor
    public Project(Long id, String title, String description, String[] technologies, String githubUrl, String liveDemoUrl) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.technologies = technologies;
        this.githubUrl = githubUrl;
        this.liveDemoUrl = liveDemoUrl;
    }

    // Standard Getters and Setters (Omitted for brevity, but generate them in Eclipse)
    // You should use Lombok for professional code, but let's stick to standard Java for now.
    
    // --- Getters ---
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String[] getTechnologies() { return technologies; }
    public String getGithubUrl() { return githubUrl; }
    public String getLiveDemoUrl() { return liveDemoUrl; }

    // --- Setters ---
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setTechnologies(String[] technologies) { this.technologies = technologies; }
    public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
    public void setLiveDemoUrl(String liveDemoUrl) { this.liveDemoUrl = liveDemoUrl; }
}