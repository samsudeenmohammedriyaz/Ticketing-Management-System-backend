package com.ticketing.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "tickets")
public class Ticket {

    @Id
    private String id;

    private String title;
    private String description;
    private Status status = Status.OPEN;

    private String createdByUserId;
    private String createdByName;
    private LocalDateTime createdAt = LocalDateTime.now();

    private String resolvedByAdminId;
    private String resolvedByName;
    private LocalDateTime resolvedAt;

    public enum Status {
        OPEN, RESOLVED
    }

    // Getters
    public String        getId()                { return id; }
    public String        getTitle()             { return title; }
    public String        getDescription()       { return description; }
    public Status        getStatus()            { return status; }
    public String        getCreatedByUserId()   { return createdByUserId; }
    public String        getCreatedByName()     { return createdByName; }
    public LocalDateTime getCreatedAt()         { return createdAt; }
    public String        getResolvedByAdminId() { return resolvedByAdminId; }
    public String        getResolvedByName()    { return resolvedByName; }
    public LocalDateTime getResolvedAt()        { return resolvedAt; }

    // Setters
    public void setId(String id)                         { this.id = id; }
    public void setTitle(String title)                   { this.title = title; }
    public void setDescription(String description)       { this.description = description; }
    public void setStatus(Status status)                 { this.status = status; }
    public void setCreatedByUserId(String id)            { this.createdByUserId = id; }
    public void setCreatedByName(String name)            { this.createdByName = name; }
    public void setCreatedAt(LocalDateTime createdAt)    { this.createdAt = createdAt; }
    public void setResolvedByAdminId(String id)          { this.resolvedByAdminId = id; }
    public void setResolvedByName(String name)           { this.resolvedByName = name; }
    public void setResolvedAt(LocalDateTime resolvedAt)  { this.resolvedAt = resolvedAt; }
}
