package com.application1.application1.Controller;

import com.application1.application1.Entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> map = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAll(){
        return new ArrayList<>(map.values());
    }

    @PostMapping
    public boolean postJ(@RequestBody JournalEntry entry){
        map.put(entry.getId(),entry);
        return true;
    }

    @GetMapping("id/{myId}")
    public JournalEntry getById(@PathVariable long myId){
        return map.get(myId);
    }

    @PutMapping("id/{myId}")
    public JournalEntry putById(@PathVariable long myId,@RequestBody JournalEntry entry){
        return map.put(myId,entry);
    }
    @DeleteMapping("id/{myId}")
    public JournalEntry deletebyId(@PathVariable long myId){
        return map.remove(myId);
    }
}
