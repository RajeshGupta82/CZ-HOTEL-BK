package com.cz.hotel.service;

import java.util.List;
import com.cz.hotel.dto.OrderTypeRequestDTO;
import com.cz.hotel.dto.OrderTypeResponseDTO;

public interface OrderTypeService {

    OrderTypeResponseDTO create(OrderTypeRequestDTO dto);

    List<OrderTypeResponseDTO> getAll();

    OrderTypeResponseDTO getById(Long id);
}