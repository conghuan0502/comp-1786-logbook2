package com.example.logbooktask2;

import java.util.Date;

public class Task {
    private String name;
    private Date createdDate;
    private long id;

    public Task(String name) {
        this.name = name;
        this.createdDate = new Date();
        this.id = System.currentTimeMillis();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public long getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", createdDate=" + createdDate +
                ", id=" + id +
                '}';
    }
}
