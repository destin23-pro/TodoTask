package com.formatiopkf48.todo_api.repository;

import com.formatiopkf48.todo_api.model.Task;
import com.formatiopkf48.todo_api.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    // NOUVELLE MÉTHODE : Compter par statut
    long countByStatus(TaskStatus status);

    // NOUVELLE MÉTHODE : Supprimer par statut
    void deleteByStatus(TaskStatus status);
}