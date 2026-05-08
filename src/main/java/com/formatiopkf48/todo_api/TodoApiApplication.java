package com.formatiopkf48.todo_api;



import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "API de Gestion de Tâches (To-Do List)",
                version = "1.0.0",
                description = """
            API REST complète pour gérer une liste de tâches.
            
            ## Fonctionnalités :
            - ✨ Créer, lire, modifier et supprimer des tâches
            -  Filtrer les tâches par statut (À faire, En cours, Terminé)
            -  Compter les tâches par statut
            - Suppression en masse par statut
            
            ## Codes de retour :
            - 200 : Succès
            - 201 : Création réussie
            - 204 : Suppression réussie
            - 400 : Requête invalide
            - 404 : Ressource non trouvée
            """,
                contact = @Contact(
                        name = "Support Technique",
                        email = "support@todoapi.com",
                        url = "https://github.com/votre-repo/todo-api"
                ),
                license = @License(
                        name = "MIT License",
                        url = "https://opensource.org/licenses/MIT"
                ),
                termsOfService = "http://swagger.io/terms/"
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Serveur de développement local"
                ),
                @Server(
                        url = "https://api.todoapp.com",
                        description = "Serveur de production"
                )
        },
        tags = {
                @Tag(name = "Gestion des tâches", description = "Opérations CRUD sur les tâches"),


        }
)
public class TodoApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(TodoApiApplication.class, args);
    }
}
