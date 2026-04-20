package com.example.hackathon.controller;

import com.example.hackathon.dto.ArtworkForm;
import com.example.hackathon.model.Artwork;
import com.example.hackathon.service.ArtworkService;
import com.example.hackathon.util.FileUploadUtil;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/artworks")
public class ArtworkController {

    private final ArtworkService artworkService;

    public ArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @GetMapping
    public String listArtworks(
            @RequestParam(name = "keyword", required = false, defaultValue = "") String keyword,
            Model model
    ) {
        List<Artwork> artworks = artworkService.search(keyword);
        model.addAttribute("artworks", artworks);
        model.addAttribute("keyword", keyword);
        return "artwork-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("artworkForm", new ArtworkForm());
        model.addAttribute("isEdit", false);
        return "artwork-form";
    }

    @PostMapping("/add")
    public String addArtwork(
            @Valid @ModelAttribute("artworkForm") ArtworkForm artworkForm,
            BindingResult bindingResult,
            Model model
    ) {
        validateCustom(artworkForm, bindingResult, false);

        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "artwork-form";
        }

        String fileName = null;
        try {
            fileName = FileUploadUtil.saveFile(artworkForm.getImageFile());
        } catch (IOException e) {
            bindingResult.rejectValue("imageFile", "upload.error", "Không thể upload file");
            model.addAttribute("isEdit", false);
            return "artwork-form";
        }

        Artwork artwork = new Artwork(
                artworkForm.getId(),
                artworkForm.getTitle().trim(),
                artworkForm.getArtist().trim(),
                artworkForm.getYear(),
                fileName
        );

        artworkService.save(artwork);
        return "redirect:/artworks";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Artwork artwork = artworkService.findById(id);
        if (artwork == null) {
            return "redirect:/artworks";
        }

        ArtworkForm form = new ArtworkForm();
        form.setId(artwork.getId());
        form.setTitle(artwork.getTitle());
        form.setArtist(artwork.getArtist());
        form.setYear(artwork.getYear());
        form.setExistingImage(artwork.getArtImage());

        model.addAttribute("artworkForm", form);
        model.addAttribute("isEdit", true);
        return "artwork-form";
    }

    @PostMapping("/edit")
    public String updateArtwork(
            @Valid @ModelAttribute("artworkForm") ArtworkForm artworkForm,
            BindingResult bindingResult,
            Model model
    ) {
        validateCustom(artworkForm, bindingResult, true);

        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "artwork-form";
        }

        String fileName = artworkForm.getExistingImage();

        if (artworkForm.getImageFile() != null && !artworkForm.getImageFile().isEmpty()) {
            try {
                fileName = FileUploadUtil.saveFile(artworkForm.getImageFile());
            } catch (IOException e) {
                bindingResult.rejectValue("imageFile", "upload.error", "Không thể upload file");
                model.addAttribute("isEdit", true);
                return "artwork-form";
            }
        }

        Artwork artwork = new Artwork(
                artworkForm.getId(),
                artworkForm.getTitle().trim(),
                artworkForm.getArtist().trim(),
                artworkForm.getYear(),
                fileName
        );

        artworkService.update(artwork);
        return "redirect:/artworks";
    }

    @GetMapping("/delete/{id}")
    public String deleteArtwork(@PathVariable("id") Long id) {
        artworkService.deleteById(id);
        return "redirect:/artworks";
    }

    private void validateCustom(ArtworkForm artworkForm, BindingResult bindingResult, boolean isEdit) {
        if (artworkForm.getArtist() != null && artworkForm.getArtist().trim().isEmpty()) {
            bindingResult.rejectValue("artist", "artist.blank", "Artist không được để trống");
        }

        if (!FileUploadUtil.isValidImage(artworkForm.getImageFile())) {
            bindingResult.rejectValue("imageFile", "image.invalid", "Chỉ chấp nhận file jpg, jpeg, png");
        }

        if (!isEdit && artworkForm.getId() != null && artworkService.existsById(artworkForm.getId())) {
            bindingResult.rejectValue("id", "id.duplicate", "ID đã tồn tại");
        }

        if (isEdit && artworkForm.getId() != null && !artworkService.existsById(artworkForm.getId())) {
            bindingResult.rejectValue("id", "id.notfound", "Không tìm thấy artwork để cập nhật");
        }
    }
}