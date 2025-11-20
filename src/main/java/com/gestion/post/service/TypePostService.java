package com.gestion.post.service;

import com.gestion.post.dto.TypePostDto;

import java.util.List;

public interface TypePostService {

    // Créer un nouveau Type de post
    TypePostDto create(TypePostDto typePostDto);

    // Mettre à jour les informations d'un Type de post
    TypePostDto update(Long id, TypePostDto typePostDto);

    // Lister tous les types de post
    List<TypePostDto> getAll();

    // Recuperer un type de post à partir de l'Id
    TypePostDto getById(Long id);

    // Recuperer un type de post à partir du libelle
    TypePostDto getByLibelle(String libelle);

    // Supprimer un type de post avec son Id
    void deleteById(Long id);
}
