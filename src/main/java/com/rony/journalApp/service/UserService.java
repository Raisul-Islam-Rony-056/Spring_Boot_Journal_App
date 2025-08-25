package com.rony.journalApp.service;

import com.rony.journalApp.entity.JournalEntity;
import com.rony.journalApp.entity.User;
import com.rony.journalApp.repository.JournalRepo;
import com.rony.journalApp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private JournalRepo journalRepo;

    public void createUser(User user){
        userRepo.save(user);
    }

    public List<User> getAllUser(){
        return userRepo.findAll();
    }

    public User getUserById(String id){
        return userRepo.findById(id).get();
    }

    public void deleteUser(String id){
        User user = userRepo.findById(id).get();
        List<JournalEntity> userJournal = user.getJournalEntityList();
        for (JournalEntity journalEntity : userJournal) {
            journalRepo.deleteById(journalEntity.getId());
        }
        userRepo.deleteById(id);
    }
}
