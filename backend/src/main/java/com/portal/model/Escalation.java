package com.portal.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "escalations")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Escalation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Complaint complaint;

    private String reason;

    @ManyToOne
    private User assignedTo; // officer/admin

    @Enumerated(EnumType.STRING)
    private Status status; // REQUESTED, ASSIGNED, RESOLVED

    private LocalDateTime createdAt;

    public enum Status { REQUESTED, ASSIGNED, RESOLVED }
}
