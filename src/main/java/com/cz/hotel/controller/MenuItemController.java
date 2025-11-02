package com.cz.hotel.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.cz.hotel.dto.MenuItemRequestDTO;
import com.cz.hotel.dto.MenuItemResponseDTO;
import com.cz.hotel.service.MenuItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

	
	
	
    public MenuItemController(MenuItemService menuItemService) {
		super();
		this.menuItemService = menuItemService;
	}

	private final MenuItemService menuItemService;

    @PostMapping
    public MenuItemResponseDTO create(@Valid @RequestBody MenuItemRequestDTO dto) {
        return menuItemService.create(dto);
    }

    @GetMapping
    public List<MenuItemResponseDTO> getAll() {
        return menuItemService.getAll();
    }

    @GetMapping("/{id}")
    public MenuItemResponseDTO getById(@PathVariable Long id) {
        return menuItemService.getById(id);
    }

    @GetMapping("/type/{orderTypeId}")
    public List<MenuItemResponseDTO> getByOrderType(@PathVariable Long orderTypeId) {
        return menuItemService.getByOrderType(orderTypeId);
    }
    
    @GetMapping("/search")
    public List<MenuItemResponseDTO> getByName(@RequestParam String name) {
        return menuItemService.getByName(name);
    }
}

