package com.gestion.post.repository;

import com.gestion.post.entity.TypePost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface TypePostRepository extends JpaRepository<TypePost, Long> {

    Optional<TypePost> findById(Long id);

    boolean existsById(Long id);

    boolean existsByLibelle(String libelle);

    List<TypePost> findAllByOrderByLibelleAsc();

    Optional<TypePost> findByLibelleContaining(String libelle);
}
