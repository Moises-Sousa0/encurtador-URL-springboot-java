package com.projeto02.urlshorter.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Link {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String linkOriginal;

    public Link(String linkOriginal) {
        this.linkOriginal = linkOriginal;
    }

    protected Link() {}

    public Long getId(){
        return id;
    }

    public String getLinkOriginal() {
        return linkOriginal;
    }
}
