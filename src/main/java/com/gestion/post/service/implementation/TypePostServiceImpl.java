package com.gestion.post.service.implementation;

import com.gestion.post.dto.TypePostDto;
import com.gestion.post.entity.TypePost;
import com.gestion.post.repository.TypePostRepository;
import com.gestion.post.service.TypePostService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TypePostServiceImpl implements TypePostService {

    @Autowired
    TypePostRepository  typePostRepository;

    @Override
    public TypePostDto create(TypePostDto typePostDto) {

        if(typePostRepository.existsByLibelle(typePostDto.getLibelle())) {
            throw new IllegalArgumentException("Le libelle " + typePostDto.getLibelle() + "existe deja");
        }

        TypePost typePost = typePostDto.toEntity();
        TypePost savedTypePost = typePostRepository.save(typePost);

        return TypePostDto.fromEntity(savedTypePost);
    }

    @Override
    public TypePostDto update(Long id, TypePostDto typePostDto) {

        TypePost existsTypePost = typePostRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Type de post avec id " + id + " n'existe pas"));

        if(!existsTypePost.getLibelle().equals(typePostDto.getLibelle())
                && typePostRepository.existsByLibelle(typePostDto.getLibelle())) {
            throw new IllegalArgumentException("Un type de post avec le libelle " + typePostDto.getLibelle() + "existe deja");
        }

        existsTypePost.setLibelle(typePostDto.getLibelle());
        existsTypePost.setDescription(typePostDto.getDescription());

        TypePost savedTypePost = typePostRepository.save(existsTypePost);

        return TypePostDto.fromEntity(savedTypePost);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TypePostDto> getAll() {
        return typePostRepository.findAllByOrderByLibelleAsc()
                .stream()
                .map(TypePostDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TypePostDto getById(Long id) {

        TypePost typePost = typePostRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Type de post avec id " + id + " n'existe pas"));

        return TypePostDto.fromEntity(typePost);
    }

    @Override
    @Transactional(readOnly = true)
    public TypePostDto getByLibelle(String libelle) {

        TypePost typePost = typePostRepository.findByLibelleContaining(libelle)
                .orElseThrow(() -> new EntityNotFoundException("Type de post avec le libelle " + libelle + " n'existe pas"));

        return TypePostDto.fromEntity(typePost);
    }

    @Override
    public void deleteById(Long id) {

        if(!typePostRepository.existsById(id)){
            throw new IllegalArgumentException("Le Type de post avec id " + id + " n'existe pas");
        }

        typePostRepository.deleteById(id);
    }
}
