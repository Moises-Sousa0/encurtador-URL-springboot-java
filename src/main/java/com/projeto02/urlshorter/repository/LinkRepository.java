package com.projeto02.urlshorter.repository;

import com.projeto02.urlshorter.entity.Link;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkRepository  extends JpaRepository<Link, Long> {
    Optional<Link> findByLinkOriginal(String linkOriginal);
}
