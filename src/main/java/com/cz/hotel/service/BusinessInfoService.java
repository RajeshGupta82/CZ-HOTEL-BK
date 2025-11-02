package com.cz.hotel.service;

import com.cz.hotel.dto.BusinessInfoRequestDTO;
import com.cz.hotel.dto.BusinessInfoResponseDTO;

public interface BusinessInfoService {

    BusinessInfoResponseDTO create(BusinessInfoRequestDTO dto);

    BusinessInfoResponseDTO update(Long id, BusinessInfoRequestDTO dto);

    BusinessInfoResponseDTO getById(Long id);
}
