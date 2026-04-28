package com.placement.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.portal.model.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {
}