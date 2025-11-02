package com.cz.hotel.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.cz.hotel.entity.MenuItem;
import com.cz.hotel.dto.MenuItemRequestDTO;
import com.cz.hotel.dto.MenuItemResponseDTO;

@Mapper(componentModel = "spring")
public interface MenuItemMapper {

    @Mapping(source = "orderTypeId", target = "orderType.id")
    MenuItem toEntity(MenuItemRequestDTO dto);

    @Mapping(source = "orderType.id", target = "orderTypeId")
    @Mapping(source = "orderType.name", target = "orderTypeName")
    MenuItemResponseDTO toResponseDto(MenuItem entity);
}
