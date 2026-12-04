package com.projeto02.urlshorter.service;

import com.projeto02.urlshorter.dto.LinkResponse;
import com.projeto02.urlshorter.entity.Link;
import com.projeto02.urlshorter.repository.LinkRepository;
import com.projeto02.urlshorter.util.Base62;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LinkService {
    private final LinkRepository linkRepository;

    public LinkService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }

    public LinkResponse cadastrar(String linkOriginal){
        Optional<Link> linkEncontrado = linkRepository.findByLinkOriginal(linkOriginal);

        Link link;
        if (linkEncontrado.isEmpty()){
            link = linkRepository.save(new Link(linkOriginal));
        } else {
            link = linkEncontrado.get();
        }
        String codigoCurto = Base62.codificar(link.getId());
        String linkCurto = "http://localhost:8080/" + codigoCurto;
        return new LinkResponse(link.getLinkOriginal(), codigoCurto, linkCurto);
    }

}
