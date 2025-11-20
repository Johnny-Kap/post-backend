package com.gestion.post.dto;

import com.gestion.post.entity.Person;
import lombok.Data;

@Data
public class PersonDto {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String ville;
    private String adresse;
    private String telephone;

    public static PersonDto fromEntity(Person person) {
        PersonDto dto = new PersonDto();
        dto.setId(person.getId());
        dto.setNom(person.getNom());
        dto.setPrenom(person.getPrenom());
        dto.setEmail(person.getEmail());
        dto.setVille(person.getVille());
        dto.setAdresse(person.getAdresse());
        dto.setTelephone(person.getTelephone());

        return dto;
    }

    public Person toEntity() {
        Person person = new Person();
        setNom(person.getNom());
        setPrenom(person.getPrenom());
        setEmail(person.getEmail());
        setVille(person.getVille());
        setAdresse(person.getAdresse());
        setTelephone(person.getTelephone());

        return person;
    }
}
