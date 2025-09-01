package com.bbva.clase06.adapters.mongo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Documento MongoDB para la entidad Task.
 * Spring Data MongoDB usa anotaciones específicas para mapear a la colección.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "tasks")
public class TaskDocument {
    
    @Id
    private String id;
    private String title;
    private boolean completed;
}
