package com.example.hackathon.service.impl;

import com.example.hackathon.model.Artwork;
import com.example.hackathon.service.ArtworkService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class ArtworkServiceImpl implements ArtworkService {

    private final List<Artwork> artworks = new ArrayList<>();

    public ArtworkServiceImpl() {
        artworks.add(new Artwork(1L, "Thiếu nữ bên hoa huệ", "Tô Ngọc Vân", 1943, null));
        artworks.add(new Artwork(2L, "Em Thúy", "Trần Văn Cẩn", 1943, null));
        artworks.add(new Artwork(3L, "Kết nạp Đảng ở Điện Biên Phủ", "Nguyễn Sáng", 1956, null));
    }

    @Override
    public List<Artwork> findAll() {
        return artworks.stream()
                .sorted(Comparator.comparing(Artwork::getId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Artwork> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }

        String lowerKeyword = keyword.trim().toLowerCase(Locale.ROOT);

        return artworks.stream()
                .filter(a -> a.getTitle().toLowerCase(Locale.ROOT).contains(lowerKeyword)
                        || a.getArtist().toLowerCase(Locale.ROOT).contains(lowerKeyword))
                .sorted(Comparator.comparing(Artwork::getId))
                .collect(Collectors.toList());
    }

    @Override
    public Artwork findById(Long id) {
        return artworks.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Artwork artwork) {
        artworks.add(artwork);
    }

    @Override
    public void update(Artwork artwork) {
        for (int i = 0; i < artworks.size(); i++) {
            if (artworks.get(i).getId().equals(artwork.getId())) {
                artworks.set(i, artwork);
                return;
            }
        }
    }

    @Override
    public void deleteById(Long id) {
        artworks.removeIf(a -> a.getId().equals(id));
    }

    @Override
    public boolean existsById(Long id) {
        return artworks.stream().anyMatch(a -> a.getId().equals(id));
    }
}