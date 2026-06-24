package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.example.idGenerator.MySequenceGenerated;

@Entity
@Table(name = "USERS")
public class User {

    @Id
    @MySequenceGenerated(name = "test")
    private Long id;
    private String username;

    public Long getId() {
        return id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
