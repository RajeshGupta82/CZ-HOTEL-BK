package com.cz.hotel.mapper;

import org.mapstruct.Mapper;

import com.cz.hotel.dto.OrderTypeRequestDTO;
import com.cz.hotel.dto.OrderTypeResponseDTO;
import com.cz.hotel.entity.OrderType;

@Mapper(componentModel = "spring")
public interface OrderTypeMapper {

    OrderType toEntity(OrderTypeRequestDTO dto);

    OrderTypeResponseDTO toResponseDto(OrderType entity);
}
