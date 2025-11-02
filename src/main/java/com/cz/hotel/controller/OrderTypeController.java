package com.cz.hotel.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.cz.hotel.dto.OrderTypeRequestDTO;
import com.cz.hotel.dto.OrderTypeResponseDTO;
import com.cz.hotel.service.OrderTypeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/order-types")
public class OrderTypeController {

    private final OrderTypeService orderTypeService;
    
    

    public OrderTypeController(OrderTypeService orderTypeService) {
		super();
		this.orderTypeService = orderTypeService;
	}

	@PostMapping
    public OrderTypeResponseDTO create(@Valid @RequestBody OrderTypeRequestDTO dto) {
        return orderTypeService.create(dto);
    }

    @GetMapping
    public List<OrderTypeResponseDTO> getAll() {
        return orderTypeService.getAll();
    }

    @GetMapping("/{id}")
    public OrderTypeResponseDTO getById(@PathVariable Long id) {
        return orderTypeService.getById(id);
    }
}

