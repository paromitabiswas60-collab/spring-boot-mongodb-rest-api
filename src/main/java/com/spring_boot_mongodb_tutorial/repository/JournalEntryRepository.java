package com.spring_boot_mongodb_tutorial.repository;

import com.spring_boot_mongodb_tutorial.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId>{
    List<JournalEntry> findByTitle(String title);

}
