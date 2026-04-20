package com.example.hackathon.service;

import com.example.hackathon.model.Artwork;

import java.util.List;

public interface ArtworkService {
    List<Artwork> findAll();

    List<Artwork> search(String keyword);

    Artwork findById(Long id);

    void save(Artwork artwork);

    void update(Artwork artwork);

    void deleteById(Long id);

    boolean existsById(Long id);
}