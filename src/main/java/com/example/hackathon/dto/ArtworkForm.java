package com.example.hackathon.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.multipart.MultipartFile;

public class ArtworkForm {
    @NotNull(message = "Id khong duoc de trong")
    private Long id;

    @NotBlank(message = "Ten tac gia khong duoc de trong")
    private String artist;

    @NotBlank(message = "Ten tac pham khong duoc de trong")
    @Size(min = 5, max = 150, message = "Ten tac pham phai tu 5-150 ki tu")
    private String title;

    @NotNull(message = "Nam sang tac khong duoc null")
    @Min(value = 1000, message = "Nam sang tac phai lon hon hoac bang 1000")
    private Integer year;

    private MultipartFile imageFile;
    private String existingImage;

    public ArtworkForm() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public MultipartFile getImageFile() {
        return imageFile;
    }

    public void setImageFile(MultipartFile imageFile) {
        this.imageFile = imageFile;
    }

    public String getExistingImage() {
        return existingImage;
    }

    public void setExistingImage(String existingImage) {
        this.existingImage = existingImage;
    }
}