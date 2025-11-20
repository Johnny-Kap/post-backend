package com.gestion.post.dto;

import com.gestion.post.entity.TypePost;
import lombok.Data;

@Data
public class TypePostDto {

    private Long id;
    private String libelle;
    private String description;

    public static TypePostDto fromEntity(TypePost typePost) {

        TypePostDto dto = new TypePostDto();
        dto.setId(typePost.getId());
        dto.setDescription(typePost.getDescription());
        dto.setLibelle(typePost.getLibelle());
        return dto;
    }

    public TypePost toEntity() {
        TypePost typePost = new TypePost();
        typePost.setId(this.getId());
        typePost.setDescription(this.getDescription());
        typePost.setLibelle(this.getLibelle());
        return typePost;
    }
}
