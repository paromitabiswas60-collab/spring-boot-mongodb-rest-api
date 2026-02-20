package com.spring_boot_mongodb_tutorial.controller;

import com.spring_boot_mongodb_tutorial.entity.JournalEntry;
import com.spring_boot_mongodb_tutorial.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final JournalEntryService journalEntryService;

    // Constructor Injection
    public JournalEntryController(JournalEntryService journalEntryService) {
        this.journalEntryService = journalEntryService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<JournalEntry>> getAll() {
        return ResponseEntity.ok(journalEntryService.getAll());
    }

    // GET BY ID
    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId myId) {
        return journalEntryService.findById(myId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE
    @PostMapping
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry) {
        myEntry.setDate(LocalDateTime.now());
        JournalEntry saved = journalEntryService.saveEntry(myEntry);
        return ResponseEntity.status(201).body(saved);   // 201 Created
    }

    // UPDATE
    @PutMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> updateJournalEntryById(
            @PathVariable ObjectId myId,
            @RequestBody JournalEntry newEntry) {

        return journalEntryService.findById(myId)
                .map(old -> {

                    if (newEntry.getTitle() != null && !newEntry.getTitle().isBlank()) {
                        old.setTitle(newEntry.getTitle());
                    }

                    if (newEntry.getContent() != null && !newEntry.getContent().isBlank()) {
                        old.setContent(newEntry.getContent());
                    }

                    JournalEntry updated = journalEntryService.saveEntry(old);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/id/{myId}")
    public ResponseEntity<Void> delete(@PathVariable ObjectId myId) {
        journalEntryService.deleteById(myId);
        return ResponseEntity.noContent().build();   // 204 No Content
    }

    // FIND BY TITLE
    @GetMapping("/title/{title}")
    public ResponseEntity<List<JournalEntry>> getByTitle(@PathVariable String title) {
        return ResponseEntity.ok(journalEntryService.findByTitle(title));
    }
}