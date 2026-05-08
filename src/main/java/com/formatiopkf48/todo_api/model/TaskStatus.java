package com.formatiopkf48.todo_api.model;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        description = "Statut possible d'une tâche",
        example = "EN_COURS",
        allowableValues = {"A_FAIRE", "EN_COURS", "TERMINE"}
)
public enum TaskStatus {
    @Schema(description = "Tâche à faire (non commencée)")
    A_FAIRE,

    @Schema(description = "Tâche en cours de réalisation")
    EN_COURS,

    @Schema(description = "Tâche terminée")
    TERMINE
}
