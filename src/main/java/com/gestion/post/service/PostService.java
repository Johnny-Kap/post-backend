package com.gestion.post.service;

import com.gestion.post.dto.PostDto;

import java.util.List;

public interface PostService {

    // Créer un nouveau post
    PostDto create(PostDto postDto);

    // Mettre à jour les informations d'un post
    PostDto update(Long id, PostDto postDto);

    // Lister tous les post
    List<PostDto> getAll();

    // Recuperer un post à partir de l'Id
    PostDto getById(Long id);

    // Recuperer un post à partir du libelle
    PostDto getByLibelle(String libelle);

    // Supprimer un post avec son Id
    void deleteById(Long id);
}
