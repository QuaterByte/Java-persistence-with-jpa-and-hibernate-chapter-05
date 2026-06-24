package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.example.idGenerator.MySequenceGenerated;

import java.math.BigDecimal;

@Entity
@org.hibernate.annotations.Immutable
public class Bid {
    @Id
    @MySequenceGenerated(name = "test")
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "ITEM_ID")
    private Item item;
    @NotNull
    private BigDecimal bigDecimal;

    public Long getId() {
        return id;
    }
    public Bid(){}

    public Bid(BigDecimal bigDecimal, Item item){
        this.item = item;
        this.bigDecimal = bigDecimal;
    }
    public Bid(Item item){
        this.item = item;
        this.item.getBids().add(this);
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Item getItem() {
        return item;
    }

    public BigDecimal getBigDecimal() {
        return bigDecimal;
    }

    public void setBigDecimal(BigDecimal bigDecimal) {
        this.bigDecimal = bigDecimal;
    }
}
