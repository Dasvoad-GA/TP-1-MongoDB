package com.bbva.clase06.service;

import com.bbva.clase06.adapters.firebase.FirestoreTaskRepository;
import com.bbva.clase06.adapters.mongo.MongoTaskMapper;
import com.bbva.clase06.adapters.mongo.MongoTaskRepository;
import com.bbva.clase06.adapters.mongo.TaskDocument;
import com.bbva.clase06.domain.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final MongoTaskRepository mongoRepository;
    private final MongoTaskMapper mongoMapper;
    private final FirestoreTaskRepository firestoreRepository;

    @Autowired
    public TaskService(MongoTaskRepository mongoRepository,
                      MongoTaskMapper mongoMapper,
                      @Nullable FirestoreTaskRepository firestoreRepository) {
        this.mongoRepository = mongoRepository;
        this.mongoMapper = mongoMapper;
        this.firestoreRepository = firestoreRepository;
    }

    public Task saveToMongo(Task task) {
        TaskDocument document = mongoMapper.toDocument(task);
        TaskDocument savedDocument = mongoRepository.save(document);
        return mongoMapper.toDomain(savedDocument);
    }

    public String saveToFirestore(Task task) {
        if (firestoreRepository == null) {
            throw new IllegalStateException("Firestore no está configurado");
        }
        return firestoreRepository.save(task);
    }

    public Task findByIdFromMongo(String id) {
        return mongoRepository.findById(id)
            .map(mongoMapper::toDomain)
            .orElse(null);
    }

    public Task findByIdFromFirestore(String id) {
        if (firestoreRepository == null) {
            throw new UnsupportedOperationException("Firebase Firestore no está configurado");
        }
        return firestoreRepository.findById(id);
    }

    public Task updateInMongo(Task task) {
        TaskDocument document = mongoMapper.toDocument(task);
        TaskDocument updatedDocument = mongoRepository.save(document);
        return mongoMapper.toDomain(updatedDocument);
    }

    public void updateInFirestore(Task task) {
        if (firestoreRepository == null) {
            throw new UnsupportedOperationException("Firebase Firestore no está configurado");
        }
        firestoreRepository.update(task);
    }

    public void deleteFromMongo(String id) {
        mongoRepository.deleteById(id);
    }

    public void deleteFromFirestore(String id) {
        if (firestoreRepository == null) {
            throw new UnsupportedOperationException("Firebase Firestore no está configurado");
        }
        firestoreRepository.deleteById(id);
    }
}
