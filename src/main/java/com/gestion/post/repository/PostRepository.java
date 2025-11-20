package com.gestion.post.repository;

import com.gestion.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    Optional<Post> findByLibelle(String libelle);

    boolean existsByLibelle(String libelle);

    List<Post> findByLibelleContaining(String libelle);
}
