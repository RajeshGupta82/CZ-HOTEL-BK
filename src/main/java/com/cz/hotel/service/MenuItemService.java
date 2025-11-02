package com.cz.hotel.service;

import java.util.List;

import com.cz.hotel.dto.MenuItemRequestDTO;
import com.cz.hotel.dto.MenuItemResponseDTO;

public interface MenuItemService {

    MenuItemResponseDTO create(MenuItemRequestDTO dto);

    List<MenuItemResponseDTO> getAll();

    MenuItemResponseDTO getById(Long id);

    List<MenuItemResponseDTO> getByOrderType(Long orderTypeId);
    
    List<MenuItemResponseDTO> getByName(String name);
    

}
