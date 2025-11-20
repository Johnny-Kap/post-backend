package com.gestion.post.controller;

import com.gestion.post.dto.PostDto;
import com.gestion.post.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    /*
    Creer un nouveau post
     */
    @PostMapping
    public ResponseEntity<PostDto> cretaPost(@RequestBody PostDto postDto) {
        PostDto created = postService.create(postDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDto> updatePost(@PathVariable Long id, @RequestBody PostDto postDto) {
        PostDto updated = postService.update(id, postDto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping
    public ResponseEntity<List<PostDto>> getAllPosts() {
        List<PostDto> getAllPost = postService.getAll();
        return ResponseEntity.ok(getAllPost);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDto> getPost(@PathVariable Long id) {
        PostDto postDto = postService.getById(id);
        return ResponseEntity.ok(postDto);
    }

    @GetMapping("/libelle/{libelle}")
    public ResponseEntity<PostDto> getPostByLibelle(@PathVariable String libelle) {
        PostDto postDto = postService.getByLibelle(libelle);
        return ResponseEntity.ok(postDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
