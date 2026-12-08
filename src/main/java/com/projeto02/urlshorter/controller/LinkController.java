package com.projeto02.urlshorter.controller;

import com.projeto02.urlshorter.dto.LinkRequest;
import com.projeto02.urlshorter.dto.LinkResponse;
import com.projeto02.urlshorter.service.LinkService;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<LinkResponse>  createLink(@Valid @RequestBody LinkRequest linkRequest) {
        LinkResponse  linkEnviado = linkService.cadastrar(linkRequest.getLinkOriginal());
        return ResponseEntity.status(HttpStatus.CREATED).body(linkEnviado);
    }

}
