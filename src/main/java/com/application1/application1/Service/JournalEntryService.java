package com.application1.application1.Service;

import com.application1.application1.Entity.JournalEntryNew;
import com.application1.application1.Entity.User;
import com.application1.application1.Repository.JournalEntryRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntryNew journalEntry, String username){
        try{
            User userInDB = userService.findByUserName(username);
            journalEntry.setDate(LocalDateTime.now());

            JournalEntryNew saved = journalEntryRepository.save(journalEntry);
            userInDB.getJournal_entries().add(saved);
            userService.saveUser(userInDB);
        }catch(Exception e){
            log.error("Error : ",e);
            throw new RuntimeException("There is the error in saving entry");
        }

    }
    public void saveEntry(JournalEntryNew journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntryNew> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntryNew> getById(ObjectId  id){
        return journalEntryRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(ObjectId MyId, String username){
        boolean removed = false;
        try {
            User userInDB = userService.findByUserName(username);
            removed = userInDB.getJournal_entries().removeIf(x -> x.getId().equals(MyId));
            if (removed) {
                userService.saveUser(userInDB);
                journalEntryRepository.deleteById(MyId);
            }
        }catch(Exception e){
            System.out.println(e);
            throw new RuntimeException("Error occured while deleting the entry ", e);
        }
        return removed;
    }
}
