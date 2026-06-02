package com.rms.service;

import com.rms.dto.*;
import com.rms.exception.ResourceNotFoundException;
import com.rms.model.*;
import com.rms.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuService {
    private final MenuRepository menuRepo;

    public MenuService(MenuRepository menuRepo) { this.menuRepo = menuRepo; }

    public List<MenuItemResponse> getAll() {
        return menuRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<MenuItemResponse> getAvailable() {
        return menuRepo.findAvailable().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public MenuItemResponse getById(Long id) {
        Menu m = menuRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Menu", "id", id));
        return toResponse(m);
    }

    @Transactional
    public MenuItemResponse create(MenuItemRequest req) {
        Menu item = switch (req.getCategory().toUpperCase()) {
            case "FOOD" -> new Food(req.getName(), req.getPrice(), "", req.getCategory());
            case "DRINK" -> new Drink(req.getName(), req.getPrice(), "", req.getCategory());
            case "DESSERT" -> new Dessert(req.getName(), req.getPrice(), "", req.getCategory());
            default -> new Food(req.getName(), req.getPrice(), "", req.getCategory());
        };
        item.setAvailable(req.getAvailable() != null ? req.getAvailable() : true);
        item.setImageUrl(req.getImageUrl());
        item.setCuisine(req.getCuisine());
        item.setPrePrepared(req.getPrePrepared() != null ? req.getPrePrepared() : false);
        return toResponse(menuRepo.save(item));
    }

    @Transactional
    public MenuItemResponse update(Long id, MenuItemRequest req) {
        Menu m = menuRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Menu", "id", id));
        m.setName(req.getName()); m.setPrice(req.getPrice());
        m.setAvailable(req.getAvailable() != null ? req.getAvailable() : m.isAvailable());
        m.setImageUrl(req.getImageUrl());
        m.setCuisine(req.getCuisine());
        m.setPrePrepared(req.getPrePrepared() != null ? req.getPrePrepared() : m.isPrePrepared());
        return toResponse(menuRepo.save(m));
    }

    @Transactional
    public void delete(Long id) {
        Menu m = menuRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Menu", "id", id));
        menuRepo.delete(m);
    }

    private MenuItemResponse toResponse(Menu m) {
        return new MenuItemResponse(m.getId(), m.getMenuID(), m.getName(), m.getPrice(),
            m.getDescription(), m.getCategory(), m.isAvailable(),
            m.getImageUrl(), m.getCuisine(), m.isPrePrepared());
    }
}
