package com.projeto02.urlshorter.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public class LinkRequest {
    @NotBlank(message = "O link não pode estar vazio")
    @URL(message = "O formato do link está incorreto")
    private String linkOriginal;

    public LinkRequest() {}

    public String getLinkOriginal() {
        return linkOriginal;
    }

    public void setLinkOriginal(String linkOriginal) {
        this.linkOriginal = linkOriginal;
    }
}
