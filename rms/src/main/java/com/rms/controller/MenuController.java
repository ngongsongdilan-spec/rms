package com.rms.controller;

import com.rms.dto.MenuItemRequest;
import com.rms.dto.MenuItemResponse;
import com.rms.service.MenuService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    private final MenuService menuService;
    public MenuController(MenuService menuService) { this.menuService = menuService; }

    @GetMapping public ResponseEntity<List<MenuItemResponse>> getAll(@RequestParam(required = false) Boolean available) {
        return ResponseEntity.ok(available != null && available ? menuService.getAvailable() : menuService.getAll());
    }
    @GetMapping("/{id}") public ResponseEntity<MenuItemResponse> getById(@PathVariable Long id) { return ResponseEntity.ok(menuService.getById(id)); }
    @PostMapping public ResponseEntity<MenuItemResponse> create(@Valid @RequestBody MenuItemRequest req) { return ResponseEntity.status(HttpStatus.CREATED).body(menuService.create(req)); }
    @PutMapping("/{id}") public ResponseEntity<MenuItemResponse> update(@PathVariable Long id, @Valid @RequestBody MenuItemRequest req) { return ResponseEntity.ok(menuService.update(id, req)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { menuService.delete(id); return ResponseEntity.noContent().build(); }
}
