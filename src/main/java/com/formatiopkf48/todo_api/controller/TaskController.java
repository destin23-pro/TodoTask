package com.formatiopkf48.todo_api.controller;

import com.formatiopkf48.todo_api.model.Task;
import com.formatiopkf48.todo_api.model.TaskStatus;
import com.formatiopkf48.todo_api.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Gestion des tâches", description = "API pour gérer les tâches (CRUD complet)")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @Operation(
            summary = "Récupérer toutes les tâches",
            description = "Retourne la liste complète de toutes les tâches. " +
                    "Si aucune tâche n'existe, retourne une liste vide."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Liste des tâches récupérée avec succès",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Task.class),
                            examples = @ExampleObject(
                                    name = "Exemple de réponse",
                                    value = """
                    [
                        {
                            "id": 1,
                            "title": "Apprendre Spring Boot",
                            "description": "Suivre le tutoriel complet",
                            "status": "EN_COURS",
                            "createdAt": "2026-05-05T10:00:00",
                            "updatedAt": "2026-05-05T10:00:00"
                        }
                    ]
                    """
                            )
                    )
            )
    })
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Récupérer une tâche par son ID",
            description = "Retourne les détails d'une tâche spécifique si elle existe."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Tâche trouvée",
                    content = @Content(schema = @Schema(implementation = Task.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tâche non trouvée",
                    content = @Content
            )
    })
    public ResponseEntity<Task> getTaskById(
            @Parameter(
                    description = "ID de la tâche à récupérer",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @GetMapping("/status/{status}")
    @Operation(
            summary = "Récupérer les tâches par statut",
            description = "Filtre les tâches en fonction de leur statut (À faire, En cours, Terminé)"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Tâches filtrées récupérées avec succès"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Statut invalide - Utilisez A_FAIRE, EN_COURS ou TERMINE"
            )
    })
    public ResponseEntity<List<Task>> getTasksByStatus(
            @Parameter(
                    description = "Statut pour filtrer les tâches",
                    example = "EN_COURS",
                    schema = @Schema(allowableValues = {"A_FAIRE", "EN_COURS", "TERMINE"})
            )
            @PathVariable TaskStatus status) {
        return ResponseEntity.ok(taskService.getTasksByStatus(status));
    }

    @PostMapping
    @Operation(
            summary = "Créer une nouvelle tâche",
            description = "Ajoute une nouvelle tâche à la liste. L'ID, createdAt et updatedAt sont générés automatiquement."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Tâche créée avec succès",
                    content = @Content(schema = @Schema(implementation = Task.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides - Le titre est obligatoire, le statut doit être valide"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Erreur serveur"
            )
    })
    public ResponseEntity<Task> createTask(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Détails de la tâche à créer",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "Tâche à faire",
                                            value = """
                            {
                                "title": "Lire un livre",
                                "description": "Lire 'Clean Code'",
                                "status": "A_FAIRE"
                            }
                            """
                                    ),
                                    @ExampleObject(
                                            name = "Tâche en cours",
                                            value = """
                            {
                                "title": "Apprendre Spring Boot",
                                "description": "Suivre le tutoriel",
                                "status": "EN_COURS"
                            }
                            """
                                    ),
                                    @ExampleObject(
                                            name = "Tâche terminée",
                                            value = """
                            {
                                "title": "Configurer PostgreSQL",
                                "description": "Installation et configuration",
                                "status": "TERMINE"
                            }
                            """
                                    )
                            }
                    )
            )
            @Valid @RequestBody Task task) {
        Task createdTask = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Mettre à jour une tâche existante",
            description = "Modifie tous les champs d'une tâche existante. Remplace complètement l'ancienne version."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Tâche mise à jour avec succès",
                    content = @Content(schema = @Schema(implementation = Task.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tâche non trouvée - L'ID spécifié n'existe pas"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides"
            )
    })
    public ResponseEntity<Task> updateTask(
            @Parameter(
                    description = "ID de la tâche à modifier",
                    example = "1",
                    required = true
            )
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nouvelles données de la tâche",
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    value = """
                        {
                            "title": "Nouveau titre",
                            "description": "Nouvelle description",
                            "status": "TERMINE"
                        }
                        """
                            )
                    )
            )
            @Valid @RequestBody Task task) {
        return ResponseEntity.ok(taskService.updateTask(id, task));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Supprimer une tâche",
            description = "Supprime définitivement une tâche de la base de données."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Tâche supprimée avec succès (pas de contenu renvoyé)"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tâche non trouvée - Impossible de supprimer"
            )
    })
    public ResponseEntity<Void> deleteTask(
            @Parameter(
                    description = "ID de la tâche à supprimer",
                    example = "1",
                    required = true
            )
            @PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/status/{status}")
    @Operation(
            summary = "Supprimer toutes les tâches d'un statut",
            description = "Supprime en masse toutes les tâches ayant un statut spécifique."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Tâches supprimées avec succès (même si aucune tâche n'existe avec ce statut)"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Statut invalide"
            )
    })
    public ResponseEntity<Void> deleteTasksByStatus(
            @Parameter(
                    description = "Statut des tâches à supprimer",
                    example = "TERMINE",
                    schema = @Schema(allowableValues = {"A_FAIRE", "EN_COURS", "TERMINE"})
            )
            @PathVariable TaskStatus status) {
        taskService.deleteAllTasksByStatus(status);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count/{status}")
    @Operation(
            summary = "Compter les tâches par statut",
            description = "Retourne le nombre de tâches qui ont un statut spécifique."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Comptage effectué avec succès",
                    content = @Content(
                            examples = @ExampleObject(
                                    value = "5",
                                    description = "Nombre de tâches"
                            )
                    )
            )
    })
    public ResponseEntity<Long> countTasksByStatus(
            @Parameter(
                    description = "Statut pour le comptage",
                    example = "A_FAIRE"
            )
            @PathVariable TaskStatus status) {
        return ResponseEntity.ok(taskService.getTaskCountByStatus(status));
    }
}