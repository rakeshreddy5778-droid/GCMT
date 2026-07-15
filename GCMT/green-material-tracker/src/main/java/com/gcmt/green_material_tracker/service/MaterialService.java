package com.gcmt.green_material_tracker.service;
import com.gcmt.green_material_tracker.model.Material;
import com.gcmt.green_material_tracker.repository.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class MaterialService {
    @Autowired
    private MaterialRepository materialRepository;
    public void add(Material material) {
        materialRepository.save(material);
    }
    public List<Material> findAll() {
        return materialRepository.findAll();
    }
    public Material findById(Long id) {
        Optional<Material> m = materialRepository.findById(id);
        return m.orElse(null);
    }
    public List<Material> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return materialRepository.findAll();
        }
        return materialRepository.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword);
    }
    public List<Material> getAllMaterials() {
        return materialRepository.findAll();
    }
    public List<Material> getByType(String type) {
        return materialRepository.findByTypeIgnoreCase(type);
    }
    public List<Material> getByCategory(String category) {
        return materialRepository.findByCategoryIgnoreCase(category);
    }
    public List<Material> findByIds(List<Long> ids) {
        return materialRepository.findAllById(ids);
    }
    public Material findFirstByNameContainingIgnoreCase(String name) {
        List<Material> list = materialRepository.findByNameContainingIgnoreCase(name);
        return list.isEmpty() ? null : list.get(0);
    }

}
