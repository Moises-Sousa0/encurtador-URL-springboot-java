package com.projeto02.urlshorter.controller;

import com.projeto02.urlshorter.dto.LinkRequest;
import com.projeto02.urlshorter.dto.LinkResponse;
import com.projeto02.urlshorter.service.LinkService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LinkController {
    private final LinkService linkService;

    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }


    @PostMapping("/urls")
    public LinkResponse createLink(@RequestBody LinkRequest linkRequest) {
        LinkResponse linkEnviado = linkService.cadastrar(linkRequest.getLinkOriginal());
        return linkEnviado;
    }

}
