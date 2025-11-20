package com.gestion.post.service.implementation;

import com.gestion.post.dto.PersonDto;
import com.gestion.post.entity.Person;
import com.gestion.post.repository.PersonRepository;
import com.gestion.post.service.PersonService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PersonServiceImpl implements PersonService {

    @Autowired
    PersonRepository personRepository;

    @Override
    public PersonDto create(PersonDto personDto) {

        if(personRepository.existsByEmail(personDto.getEmail())) {
            throw new IllegalArgumentException("Personne avec cet email " + personDto.getEmail() + " existe deja");
        }

        Person person = personDto.toEntity();
        Person savedPerson = personRepository.save(person);

        return PersonDto.fromEntity(savedPerson);
    }

    @Override
    public PersonDto update(Long id, PersonDto personDto) {

        Person existingPerson = personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Personne avec id " + id + " n'existe pas"));

        if(!existingPerson.getEmail().equals(personDto.getEmail())
                && personRepository.existsByEmail(personDto.getEmail())) {
            throw new IllegalArgumentException("Une personne avec email " + personDto.getEmail() + " existe deja");
        }

        existingPerson.setNom(personDto.getNom());
        existingPerson.setPrenom(personDto.getPrenom());
        existingPerson.setEmail(personDto.getEmail());
        existingPerson.setAdresse(personDto.getAdresse());
        existingPerson.setTelephone(personDto.getTelephone());
        existingPerson.setVille(personDto.getVille());

        Person updatedPerson = personRepository.save(existingPerson);
        return PersonDto.fromEntity(updatedPerson);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PersonDto> getAll() {
        return personRepository.findAll()
                .stream()
                .map(PersonDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PersonDto getById(Long id) {

        Person person = personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Personne avec id " + id + " n'existe pas"));

        return PersonDto.fromEntity(person);
    }

    @Override
    @Transactional(readOnly = true)
    public PersonDto getByNom(String nom) {

        Person person = personRepository.findByNom(nom)
                .orElseThrow(() -> new EntityNotFoundException("Personne avec le nom " + nom + " n'existe pas"));

        return PersonDto.fromEntity(person);
    }

    @Override
    public void deleteById(Long id) {

        if(!personRepository.existsById(id)) {
            throw  new EntityNotFoundException("Personne avec id " + id + " n'existe pas");
        }

        personRepository.deleteById(id);
    }
}
