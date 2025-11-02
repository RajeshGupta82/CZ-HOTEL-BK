package com.cz.hotel.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cz.hotel.dto.MenuItemRequestDTO;
import com.cz.hotel.dto.MenuItemResponseDTO;
import com.cz.hotel.entity.MenuItem;
import com.cz.hotel.entity.OrderType;
import com.cz.hotel.mapper.MenuItemMapper;
import com.cz.hotel.repository.MenuItemRepository;
import com.cz.hotel.repository.OrderTypeRepository;
import com.cz.hotel.service.MenuItemService;


@Service
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final OrderTypeRepository orderTypeRepository;
    private final MenuItemMapper mapper;
    
    

    public MenuItemServiceImpl(MenuItemRepository menuItemRepository, OrderTypeRepository orderTypeRepository,
			MenuItemMapper mapper) {
		super();
		this.menuItemRepository = menuItemRepository;
		this.orderTypeRepository = orderTypeRepository;
		this.mapper = mapper;
	}

	@Override
    public MenuItemResponseDTO create(MenuItemRequestDTO dto) {

        // Convert DTO → Entity
        MenuItem entity = mapper.toEntity(dto);

        // Always attach the actual OrderType entity
        OrderType orderType = orderTypeRepository.findById(dto.getOrderTypeId())
                .orElseThrow(() -> new RuntimeException("Order Type not found with id: " + dto.getOrderTypeId()));

        entity.setOrderType(orderType);

        MenuItem saved = menuItemRepository.save(entity);

        return mapper.toResponseDto(saved);
    }

    @Override
    public List<MenuItemResponseDTO> getAll() {
        return menuItemRepository.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public MenuItemResponseDTO getById(Long id) {
        MenuItem entity = menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu Item not found with id: " + id));
        return mapper.toResponseDto(entity);
    }

    @Override
    public List<MenuItemResponseDTO> getByOrderType(Long orderTypeId) {
        return menuItemRepository.findByOrderTypeId(orderTypeId)
                .stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<MenuItemResponseDTO> getByName(String name) {
        return menuItemRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
