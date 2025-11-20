package com.gestion.post.service;

import com.gestion.post.dto.PersonDto;

import java.util.List;

public interface PersonService {

    // Créer une nouvelle personne
    PersonDto create(PersonDto personDto);

    // Mettre à jour les informations d'une personne
    PersonDto update(Long id, PersonDto personDto);

    // Lister toutes les personnes
    List<PersonDto> getAll();

    // Recuperer une personne à partir de l'Id
    PersonDto getById(Long id);

    // Recuperer une personne à partir du libelle
    PersonDto getByNom(String nom);

    // Supprimer une personne avec son Id
    void deleteById(Long id);
}
