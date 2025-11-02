package com.cz.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cz.hotel.entity.BusinessInfo;

@Repository
public interface BusinessInfoRepository extends JpaRepository<BusinessInfo, Long> {

}
