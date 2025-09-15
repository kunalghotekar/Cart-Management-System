package com.foodnfun.favrioutes.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class User {
    
    @Id
    private String emailId;
    private List<Items> items = new ArrayList<>(); // ✅ initialized, avoids null

    public User() {
    }

    public User(String emailId, List<Items> items) {
        this.emailId = emailId;
        // ✅ ensure list is not null
        this.items = (items != null) ? items : new ArrayList<>();
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public List<Items> getItems() {
        return items;
    }

    public void setItems(List<Items> items) {
        // ✅ safe setter
        this.items = (items != null) ? items : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "User [emailId=" + emailId + ", items=" + items + "]";
    }
}
