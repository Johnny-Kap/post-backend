package com.gestion.post.controller;

import com.gestion.post.dto.PersonDto;
import com.gestion.post.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    @Autowired
    private PersonService personService;

    @PostMapping
    public ResponseEntity<PersonDto> create(@RequestBody PersonDto personDto) {
        PersonDto createdPerson = personService.create(personDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPerson);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonDto> update(@PathVariable Long id, @RequestBody PersonDto personDto) {
        PersonDto updatedPerson = personService.update(id, personDto);
        return ResponseEntity.ok(updatedPerson);
    }

    @GetMapping
    public ResponseEntity<List<PersonDto>> getAll() {
        List<PersonDto> getAllPerson = personService.getAll();
        return ResponseEntity.ok(getAllPerson);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDto> getById(@PathVariable Long id) {
        PersonDto getPerson = personService.getById(id);
        return ResponseEntity.ok(getPerson);
    }

    @GetMapping("/nom/{nom}")
    public ResponseEntity<PersonDto> getByNom(@PathVariable String nom) {
        PersonDto getPersonNom = personService.getByNom(nom);
        return ResponseEntity.ok(getPersonNom);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        personService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
