package com.portfolio.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity @Table(name = "projects")
public class Project extends BaseEntity { public String title, description, technologies, imageUrl, githubUrl, liveUrl; }
