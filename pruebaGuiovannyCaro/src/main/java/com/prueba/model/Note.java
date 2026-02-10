package com.prueba.model;

import java.util.Date;

public class Note {
   Integer   id;
   Integer       clientId;
   String   title;
   Date createdAt;

    public Note(Integer id, Integer clientId, String title, Date createdAt) {
        this.id = id;
        this.clientId = clientId;
        this.title = title;
        this.createdAt = createdAt;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setClientId(Integer clientId) {
        this.clientId = clientId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public Integer getClientId() {
        return clientId;
    }

    public String getTitle() {
        return title;
    }

    public Date getCreatedAt() {
        return createdAt;
    }
}
