package com.gestion.post.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TypePost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String libelle;

    @Column(columnDefinition = "TEXT")
    private String description;
}
