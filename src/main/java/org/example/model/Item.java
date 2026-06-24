package org.example.model;

import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.idGenerator.MySequenceGenerated;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Parameter;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;


@Entity
@DynamicInsert
@DynamicUpdate
public class Item {

    @Id
    @MySequenceGenerated(name = "mySequence", initialValue = 1000, increment_size = 10)
    private  Long id;
    @NotNull
    @Size(
            min = 3,
            max = 255,
            message = "Name is required, Maximum of 255"
    )
    private String name;
    @Future
    private LocalDate auctionEnd;
    @Version
    private long version;
    @Transient
    private Set<Bid> bids = new HashSet<>();

    public void setAuctionEnd(LocalDate auctionEnd){
        this.auctionEnd = auctionEnd;
    }

    public long getVersion(){
        return this.version;
    }

    public LocalDate getAuctionEnd() {
        return auctionEnd;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }
    public Set<Bid> getBids(){
       return this.bids;
    }


}
