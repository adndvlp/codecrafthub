package com.codecrafthub.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

// Model class representing a course.
// Field names in Java are camelCase; @JsonProperty maps them to the
// snake_case names used in the JSON requests/responses
// (target_date, created_at). The remaining fields (id, name,
// description, status) are already single words, so they stay the same.
@JsonPropertyOrder({"id", "name", "description", "target_date", "status", "created_at"})
public class Course {

    private Integer id;              // auto-generated, starting from 1
    private String name;             // required
    private String description;      // required

    @JsonProperty("target_date")
    private String targetDate;       // required, format YYYY-MM-DD

    private String status;           // required: "Not Started", "In Progress" or "Completed"

    @JsonProperty("created_at")
    private String createdAt;        // auto-generated timestamp "yyyy-MM-dd HH:mm:ss"

    // Constructors
    public Course() {}

    public Course(Integer id, String name, String description, String targetDate, String status, String createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.targetDate = targetDate;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTargetDate() { return targetDate; }
    public void setTargetDate(String targetDate) { this.targetDate = targetDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", targetDate='" + targetDate + '\'' +
                ", status='" + status + '\'' +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }
}
