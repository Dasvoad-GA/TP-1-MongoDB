package com.bbva.clase06.adapters.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MongoTaskRepository extends MongoRepository<TaskDocument, String> {
}
