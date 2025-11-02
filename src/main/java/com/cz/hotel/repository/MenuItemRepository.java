package com.cz.hotel.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cz.hotel.entity.MenuItem;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    List<MenuItem> findByOrderTypeId(Long orderTypeId);
    
    List<MenuItem> findByNameContainingIgnoreCase(String name);

}