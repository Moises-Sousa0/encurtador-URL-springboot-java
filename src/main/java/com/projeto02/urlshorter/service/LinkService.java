package com.projeto02.urlshorter.service;

import com.projeto02.urlshorter.repository.LinkRepository;
import org.springframework.stereotype.Service;

@Service
public class LinkService {
    private final LinkRepository linkRepository;

    public LinkService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }
}
