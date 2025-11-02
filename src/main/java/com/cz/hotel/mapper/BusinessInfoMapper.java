package com.cz.hotel.mapper;

import org.mapstruct.Mapper;
import com.cz.hotel.entity.BusinessInfo;
import com.cz.hotel.dto.BusinessInfoRequestDTO;
import com.cz.hotel.dto.BusinessInfoResponseDTO;

@Mapper(componentModel = "spring")
public interface BusinessInfoMapper {

    BusinessInfo toEntity(BusinessInfoRequestDTO dto);

    BusinessInfoResponseDTO toResponseDto(BusinessInfo entity);
}
