package com.gestion.post.dto;

import com.gestion.post.entity.Post;
import com.gestion.post.entity.TypePost;
import com.gestion.post.repository.PostRepository;
import com.gestion.post.repository.TypePostRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.Data;

@Data
public class PostDto {

    private Long id;
    private String libelle;
    private String description;
    private String link;
    private TypePost typePost;

    // Conversion Entity -> DTO
    public static PostDto fromEntity(Post post) {

        if(post == null) {
            return null;
        }

        PostDto dto = new PostDto();
        dto.setId(post.getId());
        dto.setLibelle(post.getLibelle());
        dto.setDescription(post.getDescription());
        dto.setLink(post.getLink());

        if(post.getTypePost() != null) {
            dto.setTypePost(TypePostDto.fromEntity(post.getTypePost()).toEntity());
        }

        return dto;
    }

    public Post toEntity() {
        Post post = new Post();
        setLibelle(post.getLibelle());
        setDescription(post.getDescription());
        setLink(post.getLink());

        return post;
    }

    public Post toEntity(TypePostRepository typePostRepository) {

        Post post = new Post();

        if(this.id != null) {
            post.setId(this.id);
        }

        post.setLibelle(this.libelle);
        post.setDescription(this.description);
        post.setLink(this.link);

        if(this.typePost != null && this.typePost.getId() != null) {
            TypePost typePostEntity = typePostRepository.findById(this.typePost.getId())
                    .orElseThrow(() -> new EntityNotFoundException("TypePost avec id " + this.typePost.getId() + "non trouvé"));
            post.setTypePost(typePostEntity);
        }

        return post;
    }

    public void updateEntity (Post post, TypePostRepository typePostRepository) {

        post.setLibelle(this.libelle);
        post.setDescription(this.description);
        post.setLink(this.link);

        if(this.typePost != null && this.typePost.getId() != null) {

            TypePost typePostEntity = typePostRepository.findById(this.typePost.getId())
                    .orElseThrow(() -> new EntityNotFoundException("Type post avec id" + this.typePost.getId() + "non trouvé"));

            post.setTypePost(typePostEntity);
        }
    }
}
