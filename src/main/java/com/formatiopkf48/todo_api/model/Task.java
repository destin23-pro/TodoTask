package com.formatiopkf48.todo_api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Représente une tâche dans la liste de choses à faire")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Identifiant unique de la tâche",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @Column(nullable = false, length = 100)
    @Schema(
            description = "Titre de la tâche",
            example = "Apprendre Spring Boot",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minLength = 1,
            maxLength = 100
    )
    private String title;

    @Column(length = 500)
    @Schema(
            description = "Description détaillée de la tâche",
            example = "Suivre un tutoriel complet sur Spring Boot 3",
            maxLength = 500
    )
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Schema(
            description = "Statut actuel de la tâche",
            example = "EN_COURS",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private TaskStatus status;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    @Schema(
            description = "Date et heure de création de la tâche",
            example = "2026-05-05T10:30:00.123",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    @Schema(
            description = "Date et heure de dernière modification",
            example = "2026-05-05T15:45:00.456",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private LocalDateTime updatedAt;
}