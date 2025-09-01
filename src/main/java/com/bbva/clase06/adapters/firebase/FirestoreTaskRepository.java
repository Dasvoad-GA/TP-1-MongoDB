package com.bbva.clase06.adapters.firebase;

import com.bbva.clase06.domain.Task;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Repository
@ConditionalOnProperty(name = "firebase.credentials")
public class FirestoreTaskRepository {
    
    private final Firestore firestore;
    private static final String COLLECTION_NAME = "tasks";
    
    public FirestoreTaskRepository(Firestore firestore) {
        this.firestore = firestore;
    }
    
    public String save(Task task) {
        try {
            Map<String, Object> taskData = new HashMap<>();
            taskData.put("title", task.getTitle());
            taskData.put("completed", task.isCompleted());
            DocumentReference docRef = firestore.collection(COLLECTION_NAME).add(taskData).get();
            return docRef.getId();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Error al guardar tarea en Firestore", e);
        }
    }
    
    public Task findById(String id) {
        try {
            DocumentReference docRef = firestore.collection(COLLECTION_NAME).document(id);
            ApiFuture<DocumentSnapshot> future = docRef.get();
            DocumentSnapshot document = future.get();
            if (document.exists()) {
                String title = document.getString("title");
                Boolean completed = document.getBoolean("completed");
                Task task = new Task();
                task.setId(document.getId());
                task.setTitle(title);
                task.setCompleted(completed != null ? completed : false);
                return task;
            } else {
                return null;
            }
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Error al buscar tarea en Firestore", e);
        }
    }
    
    public void update(Task task) {
        try {
            Map<String, Object> taskData = new HashMap<>();
            taskData.put("title", task.getTitle());
            taskData.put("completed", task.isCompleted());
            DocumentReference docRef = firestore.collection(COLLECTION_NAME).document(task.getId());
            ApiFuture<WriteResult> future = docRef.update(taskData);
            future.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Error al actualizar tarea en Firestore", e);
        }
    }
    
    public void deleteById(String id) {
        try {
            DocumentReference docRef = firestore.collection(COLLECTION_NAME).document(id);
            ApiFuture<WriteResult> future = docRef.delete();
            future.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Error al eliminar tarea en Firestore", e);
        }
    }
}
