package com.cz.hotel.service;


import org.springframework.stereotype.Service;

import com.cz.hotel.dto.BusinessInfoRequestDTO;
import com.cz.hotel.dto.BusinessInfoResponseDTO;
import com.cz.hotel.entity.BusinessInfo;
import com.cz.hotel.mapper.BusinessInfoMapper;
import com.cz.hotel.repository.BusinessInfoRepository;
import com.cz.hotel.service.BusinessInfoService;


@Service
public class BusinessInfoServiceImpl implements BusinessInfoService {

    private final BusinessInfoRepository repo;
    private final BusinessInfoMapper mapper;
    
    

    public BusinessInfoServiceImpl(BusinessInfoRepository repo, BusinessInfoMapper mapper) {
		super();
		this.repo = repo;
		this.mapper = mapper;
	}

	@Override
    public BusinessInfoResponseDTO create(BusinessInfoRequestDTO dto) {
        BusinessInfo entity = mapper.toEntity(dto);
        BusinessInfo saved = repo.save(entity);
        return mapper.toResponseDto(saved);
    }

    @Override
    public BusinessInfoResponseDTO update(Long id, BusinessInfoRequestDTO dto) {
        BusinessInfo entity = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Business Info not found"));

        entity.setBusinessName(dto.getBusinessName());
        entity.setGstNumber(dto.getGstNumber());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
        entity.setAddress(dto.getAddress());

        BusinessInfo saved = repo.save(entity);
        return mapper.toResponseDto(saved);
    }

    @Override
    public BusinessInfoResponseDTO getById(Long id) {
        BusinessInfo entity = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Business Info not found"));
        return mapper.toResponseDto(entity);
    }
}

