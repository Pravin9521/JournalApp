package com.application1.application1.Controller;

import com.application1.application1.Entity.JournalEntryNew;
import com.application1.application1.Entity.User;
import com.application1.application1.Service.JournalEntryService;
import com.application1.application1.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("journalnew")
public class JournalEntryControllerNew {
    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllJournalEntriesOfUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userInDB = userService.findByUserName(username);
        List<JournalEntryNew> all = userInDB.getJournal_entries();
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity<>(all ,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<JournalEntryNew> postJ(@RequestBody JournalEntryNew MyEntry){
        try{
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            journalEntryService.saveEntry(MyEntry,username);
            return new ResponseEntity<>(MyEntry,HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("id/{myId}")
    public ResponseEntity<?> getById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUserName(username);
        List<JournalEntryNew> collect = user.getJournal_entries().stream().filter(x->x.getId().equals(myId)).collect(Collectors.toList());
        if(collect!=null){
            Optional<JournalEntryNew> journalEntryNew = journalEntryService.getById(myId);
            if(journalEntryNew.isPresent()){
                return new ResponseEntity<>(journalEntryNew.get(), HttpStatus.OK);
            }
        }

       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("id/{myId}")
    public ResponseEntity<?> putById(@PathVariable ObjectId myId,@RequestBody JournalEntryNew entry){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUserName(username);
        List<JournalEntryNew> collect = user.getJournal_entries().stream().filter(x->x.getId().equals(myId)).collect(Collectors.toList());
        if(collect!=null){
            Optional<JournalEntryNew> journalEntryNew = journalEntryService.getById(myId);
            if(journalEntryNew.isPresent()){
                JournalEntryNew old = journalEntryNew.get();
                old.setTitle((entry.getTitle()!=null)?entry.getTitle(): old.getTitle());
                old.setDescription((entry.getDescription()!=null)?entry.getDescription():old.getDescription());
                journalEntryService.saveEntry(old, username);
                return new ResponseEntity<>(old,HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);


    }

    @DeleteMapping("id/{myId}")
    public ResponseEntity<?> deletebyId(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        boolean removed = journalEntryService.deleteById(myId, username);
        if(removed){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}


