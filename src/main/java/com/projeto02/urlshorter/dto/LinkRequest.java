package com.projeto02.urlshorter.dto;

public class LinkRequest {
    private String linkOriginal;

    public LinkRequest() {}

    public String getLinkOriginal() {
        return linkOriginal;
    }

    public void setLinkOriginal(String linkOriginal) {
        this.linkOriginal = linkOriginal;
    }
}
