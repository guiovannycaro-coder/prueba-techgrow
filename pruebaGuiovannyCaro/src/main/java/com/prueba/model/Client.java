package com.prueba.model;

public class Client {
    Integer id;
    String name;

    public Client(String name, Integer id) {
        this.name = name;
        this.id = id;
    }

    public Client() {

    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
