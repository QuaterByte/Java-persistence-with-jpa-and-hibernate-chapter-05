package org.example.another.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import org.example.idGenerator.MySequenceGenerated;
import org.example.model.User;

@Entity(name = "AuctionItem")
public class Item {
    @Id
    @MySequenceGenerated(name = "west")
    private Long id;
    private String name;
    @ManyToOne
    private User seller;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getSeller() {
        return seller;
    }

    public void setSeller(User seller) {
        this.seller = seller;
    }
}
