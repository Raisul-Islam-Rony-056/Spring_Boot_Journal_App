package com.rony.journalApp.controller;

import com.rony.journalApp.entity.JournalEntity;
import com.rony.journalApp.service.JournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/journal")
public class JournalController {
   @Autowired
   private JournalService journalService;

    @GetMapping("/all/{userId}")
    public List<JournalEntity> getAll(@PathVariable String userId){
        return journalService.getAllJournals(userId);
    }

    @PostMapping("/create/{userId}")
    public void createJournal(@RequestBody JournalEntity journal, @PathVariable String userId){
        journalService.createJournal(journal,userId);
    }
    @GetMapping("/{id}")
    public JournalEntity getJournalById(@PathVariable int id){
        return journalService.getJournalById(id);
    }

    @DeleteMapping("/delete/{userId}/{journalId}")
    public void deleteJournal(@PathVariable String userId, @PathVariable int journalId){
        journalService.deleteJournal(journalId,userId);
    }
}
