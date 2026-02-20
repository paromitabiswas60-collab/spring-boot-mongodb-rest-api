package com.spring_boot_mongodb_tutorial.service;

import com.spring_boot_mongodb_tutorial.entity.JournalEntry;
import com.spring_boot_mongodb_tutorial.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    private final JournalEntryRepository journalEntryRepository;

    private static final Logger logger =
            LoggerFactory.getLogger(JournalEntryService.class);

    // Constructor Injection
    public JournalEntryService(JournalEntryRepository journalEntryRepository) {
        this.journalEntryRepository = journalEntryRepository;
    }


    public JournalEntry saveEntry(JournalEntry journalEntry){
        logger.info("Saving journal entry with title: {}", journalEntry.getTitle());
        return journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }


    public void deleteById(ObjectId id){
        logger.info("Deleting journal entry with id: {}", id);
        journalEntryRepository.deleteById(id);
    }

    public List<JournalEntry> findByTitle(String title){
        logger.info("Searching journal entries by title: {}", title);
        return journalEntryRepository.findByTitle(title);
    }
}