package com.portal.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Comment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Complaint complaint;

    @ManyToOne
    private User user; // can be null for anonymous

    @Column(columnDefinition = "TEXT")
    private String text;

    private String role; // CITIZEN/OFFICER/ADMIN/SYSTEM

    private LocalDateTime createdAt;
}
