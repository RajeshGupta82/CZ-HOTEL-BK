package com.cz.hotel.controller;


import org.springframework.web.bind.annotation.*;

import com.cz.hotel.dto.BusinessInfoRequestDTO;
import com.cz.hotel.dto.BusinessInfoResponseDTO;
import com.cz.hotel.service.BusinessInfoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/business")
public class BusinessInfoController {

    private final BusinessInfoService service;

    
    
    public BusinessInfoController(BusinessInfoService service) {
		super();
		this.service = service;
	}

	@PostMapping
    public BusinessInfoResponseDTO create(@Valid @RequestBody BusinessInfoRequestDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public BusinessInfoResponseDTO update(
            @PathVariable Long id, 
            @Valid @RequestBody BusinessInfoRequestDTO dto) {
        return service.update(id, dto);
    }

    @GetMapping("/{id}")
    public BusinessInfoResponseDTO get(@PathVariable Long id) {
        return service.getById(id);
    }
}
