package com.cz.hotel.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cz.hotel.dto.OrderTypeRequestDTO;
import com.cz.hotel.dto.OrderTypeResponseDTO;
import com.cz.hotel.entity.OrderType;
import com.cz.hotel.mapper.OrderTypeMapper;
import com.cz.hotel.repository.OrderTypeRepository;


@Service
public class OrderTypeServiceImpl implements OrderTypeService {

    private final OrderTypeRepository orderTypeRepository;
    private final OrderTypeMapper mapper;

    
    
    public OrderTypeServiceImpl(OrderTypeRepository orderTypeRepository, OrderTypeMapper mapper) {
		super();
		this.orderTypeRepository = orderTypeRepository;
		this.mapper = mapper;
	}

	@Override
    public OrderTypeResponseDTO create(OrderTypeRequestDTO dto) {
        OrderType entity = mapper.toEntity(dto);
        OrderType saved = orderTypeRepository.save(entity);
        return mapper.toResponseDto(saved);
    }

    @Override
    public List<OrderTypeResponseDTO> getAll() {
        return orderTypeRepository.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderTypeResponseDTO getById(Long id) {
        OrderType entity = orderTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order Type not found with id: " + id));
        return mapper.toResponseDto(entity);
    }
}
