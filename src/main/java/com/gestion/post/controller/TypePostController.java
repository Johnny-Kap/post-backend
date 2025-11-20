package com.gestion.post.controller;

import com.gestion.post.dto.TypePostDto;
import com.gestion.post.service.TypePostService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type-posts")
public class TypePostController {

    @Autowired
    private TypePostService typePostService;

    /*
    Créer un nouveau Type de Post
     */
    @PostMapping
    public ResponseEntity<TypePostDto> createTypePost(@RequestBody TypePostDto typePostDto) {
        TypePostDto created = typePostService.create(typePostDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /*
    Mettre à jour un Type de post à partir de l'id
     */
    @PutMapping("/{id}")
    public ResponseEntity<TypePostDto> updateTypePost(@PathVariable Long id, @RequestBody TypePostDto typePostDto) {

        TypePostDto updated = typePostService.update(id, typePostDto);
        return ResponseEntity.ok(updated);
    }

    /*
    Récuperer tous les types de post
     */
    @GetMapping
    public ResponseEntity<List<TypePostDto>> getAllTypePosts() {

        List<TypePostDto> typePosts = typePostService.getAll();
        return ResponseEntity.ok(typePosts);
    }

    /*
    Récuperer un type de post a partir de l'id
     */
    @GetMapping("/{id}")
    public ResponseEntity<TypePostDto> getTypePostId(@PathVariable Long id) {
        TypePostDto typePost = typePostService.getById(id);
        return ResponseEntity.ok(typePost);
    }

    /*
    Recuperer un type de post a partir du libelle
     */
    @GetMapping("/libelle/{libelle}")
    public ResponseEntity<TypePostDto> getTypePostByLibelle(@PathVariable String libelle) {
        TypePostDto typePostLibelle = typePostService.getByLibelle(libelle);
        return ResponseEntity.ok(typePostLibelle);
    }

    /*
    Supprimer un type de post a partir de l'id
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<TypePostDto> deleteTypePost(@PathVariable Long id) {
        typePostService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
