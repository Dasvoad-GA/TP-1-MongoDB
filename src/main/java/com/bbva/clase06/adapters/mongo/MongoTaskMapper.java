package com.bbva.clase06.adapters.mongo;

import com.bbva.clase06.domain.Task;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre la entidad de dominio Task y el documento MongoDB TaskDocument.
 * Spring Data MongoDB maneja automáticamente la conversión de tipos básicos.
 */
@Component
public class MongoTaskMapper {
    
    /**
     * Convierte una entidad Task a un documento MongoDB
     */
    public TaskDocument toDocument(Task task) {
        return new TaskDocument(
            task.getId(),
            task.getTitle(),
            task.isCompleted()
        );
    }
    
    /**
     * Convierte un documento MongoDB a una entidad Task
     */
    public Task toDomain(TaskDocument document) {
        return new Task(
            document.getId(),
            document.getTitle(),
            document.isCompleted()
        );
    }
}
