package com.example.techerp;

public class AllProjects {
    public String projectName, description, status;

    public AllProjects() {

    }

    public AllProjects(String projectName, String description, String status)
    {
        this.projectName = projectName;
        this.description = description;
        this.status = status;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }
}