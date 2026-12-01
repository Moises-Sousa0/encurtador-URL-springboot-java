package com.projeto02.urlshorter.service;

import com.projeto02.urlshorter.entity.Link;
import com.projeto02.urlshorter.repository.LinkRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LinkService {
    private final LinkRepository linkRepository;

    public LinkService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }

    public Link cadastrar(String linkOriginal){
        Optional<Link> linkEncontrado = linkRepository.findByLinkOriginal(linkOriginal);
        if (linkEncontrado.isEmpty()){
            return linkRepository.save(new Link(linkOriginal));
        }
        return linkEncontrado.get();
    }

}
