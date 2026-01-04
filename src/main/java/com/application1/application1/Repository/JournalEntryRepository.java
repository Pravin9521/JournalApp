package com.application1.application1.Repository;

import com.application1.application1.Controller.JournalEntryControllerNew;
import com.application1.application1.Entity.JournalEntryNew;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface JournalEntryRepository extends MongoRepository<JournalEntryNew, ObjectId> {

    List<JournalEntryNew> id(ObjectId id);
}
