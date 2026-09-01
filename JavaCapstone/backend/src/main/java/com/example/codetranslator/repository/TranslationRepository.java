package com.example.codetranslator.repository;

import com.example.codetranslator.entity.Translation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TranslationRepository extends JpaRepository<Translation, String> {

    List<Translation> findAllByOrderByCreatedAtDesc();

    Page<Translation> findAllByOrderByCreatedAtDesc(Pageable pageable);

    List<Translation> findTop10ByOrderByCreatedAtDesc();
}
