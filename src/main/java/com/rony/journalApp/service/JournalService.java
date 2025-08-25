package com.rony.journalApp.service;

import com.rony.journalApp.entity.JournalEntity;
import com.rony.journalApp.entity.User;
import com.rony.journalApp.repository.JournalRepo;
import com.rony.journalApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JournalService {
    @Autowired
    private JournalRepo journalRepo;
    @Autowired
    private UserRepo userRepo;

    public void createJournal(JournalEntity journal,String userId) {
        User user = userRepo.findById(userId).get();
        user.getJournalEntityList().add(journal);
        userRepo.save(user);
        journalRepo.save(journal);
        return;
    }

    public List<JournalEntity> getAllJournals(String userId) {
        User user = userRepo.findById(userId).get();
        return user.getJournalEntityList();
    }

    public JournalEntity getJournalById(int id) {
        return journalRepo.findById(id).orElse(null);
    }

    public void deleteJournal(int journalId, String userId) {
       User user = userRepo.findById(userId).get();
       user.getJournalEntityList().removeIf(journalEntity -> journalEntity.getId() == journalId);
       userRepo.save(user);
       journalRepo.deleteById(journalId);
    }
}
