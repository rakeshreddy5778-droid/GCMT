package com.gcmt.green_material_tracker.repository;

import com.gcmt.green_material_tracker.model.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaterialRepository extends JpaRepository<Material, Long> {

    List<Material> findByTypeIgnoreCase(String type);

    List<Material> findByCategoryIgnoreCase(String category);

    List<Material> findByNameContainingIgnoreCase(String name);

    List<Material> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(String name, String category);

}
