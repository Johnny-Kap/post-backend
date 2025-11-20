package com.gestion.post.service.implementation;

import com.gestion.post.dto.PostDto;
import com.gestion.post.entity.Post;
import com.gestion.post.repository.PostRepository;
import com.gestion.post.repository.TypePostRepository;
import com.gestion.post.service.PostService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private TypePostRepository typePostRepository;

    @Override
    public PostDto create(PostDto postDto) {

        if(postRepository.existsByLibelle(postDto.getLibelle())){
            throw new IllegalArgumentException("Libelle existente pour " + postDto.getLibelle());
        }

        Post post = postDto.toEntity(typePostRepository);
        Post savedPost = postRepository.save(post);

        return PostDto.fromEntity(savedPost);
    }

    @Override
    public PostDto update(Long id, PostDto postDto) {

        Post existPost = postRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Post avec id " + id + " non trouvé"));

        if(!existPost.getLibelle().equals(postDto.getLibelle()) && postRepository.existsByLibelle(postDto.getLibelle())){

            throw new IllegalArgumentException("Libelle existente pour " + postDto.getLibelle());
        }

        postDto.updateEntity(existPost, typePostRepository);
        Post savedPost = postRepository.save(existPost);

        return PostDto.fromEntity(savedPost);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostDto> getAll() {
        return postRepository.findAll()
                .stream()
                .map(PostDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PostDto getById(Long id) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Post non trouvé"));

        return PostDto.fromEntity(post);
    }

    @Override
    @Transactional(readOnly = true)
    public PostDto getByLibelle(String libelle) {

        Post post = postRepository.findByLibelle(libelle)
                .orElseThrow(() -> new EntityNotFoundException("Post non trouvé"));

        return PostDto.fromEntity(post);
    }

    @Override
    public void deleteById(Long id) {

        if(!postRepository.existsById(id)){
            throw new EntityNotFoundException("Post non trouvé");
        }

        postRepository.deleteById(id);
    }
}
