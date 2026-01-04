package com.application1.application1.Entity;

public class JournalEntry {
    private long id;
    private String title;
    private String description;

    public void setId(long id){
        this.id = id;
    }
    public long getId(){
        return id;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
