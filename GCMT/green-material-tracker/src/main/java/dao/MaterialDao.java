package com.gcmt.green_material_tracker.dao;
import com.gcmt.green_material_tracker.model.Material;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
@Repository
public class MaterialDao {
    @Autowired
    private JdbcTemplate jdbc;
    private Material mapRow(ResultSet rs, int rowNum) throws SQLException {
        Material m = new Material();
        m.setId(rs.getLong("id"));
        m.setName(rs.getString("name"));
        m.setCategory(rs.getString("category"));
        m.setSubstituteFor(rs.getString("substitute_for"));
        m.setCostPerUnit(rs.getDouble("cost_per_unit"));
        m.setUnit(rs.getString("unit"));
        m.setEcoScore(rs.getInt("eco_score"));
        m.setStrength(rs.getString("strength"));
        m.setDurability(rs.getString("durability"));
        m.setEnvBenefit(rs.getString("env_benefit"));
        m.setAvailability(rs.getString("availability"));
        m.setSupplier(rs.getString("supplier"));
        m.setRating(rs.getDouble("rating"));
        m.setImageFilename(rs.getString("image_filename"));
        m.setBuyLink(rs.getString("buy_link"));
        return m;
    }
    public List<Material> findAll() {
        String sql = "SELECT * FROM materials";
        return jdbc.query(sql, this::mapRow);
    }
    public Material findById(Long id) {
        String sql = "SELECT * FROM materials WHERE id = ?";
        try {
            return jdbc.queryForObject(sql, new Object[]{id}, this::mapRow);
        } catch (EmptyResultDataAccessException ex) {
            return null;
        }
    }
    public List<Material> findByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) return Collections.emptyList();
        String placeholders = IntStream.range(0, ids.size()).mapToObj(i -> "?").collect(Collectors.joining(","));
        String sql = "SELECT * FROM materials WHERE id IN (" + placeholders + ")";
        Object[] params = ids.toArray(new Object[0]);
        return jdbc.query(sql, params, this::mapRow);
    }
    public List<Material> search(String pattern) {
        String sql = "SELECT * FROM materials WHERE LOWER(name) LIKE ? OR LOWER(substitute_for) LIKE ? OR LOWER(category) LIKE ? OR LOWER(supplier) LIKE ?";
        return jdbc.query(sql, new Object[]{pattern, pattern, pattern, pattern}, this::mapRow);
    }
    public Material findFirstByNameContainingIgnoreCase(String namePart) {
        String sql = "SELECT * FROM materials WHERE LOWER(name) LIKE ? LIMIT 1";
        List<Material> list = jdbc.query(sql, new Object[]{"%" + namePart.toLowerCase() + "%"}, this::mapRow);
        return list.isEmpty() ? null : list.get(0);
    }
    public boolean add(Material m) {
        String sql = "INSERT INTO materials (name, category, substitute_for, cost_per_unit, unit, eco_score, strength, durability, env_benefit, availability, supplier, rating, image_filename, buy_link) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbc.update(sql,
                m.getName(), m.getCategory(), m.getSubstituteFor(),
                m.getCostPerUnit(), m.getUnit(), m.getEcoScore(),
                m.getStrength(), m.getDurability(), m.getEnvBenefit(),
                m.getAvailability(), m.getSupplier(), m.getRating(),
                m.getImageFilename(), m.getBuyLink()
        ) > 0;
    }
    public boolean update(Material m) {
        String sql = "UPDATE materials SET name=?, category=?, substitute_for=?, cost_per_unit=?, unit=?, eco_score=?, strength=?, durability=?, env_benefit=?, availability=?, supplier=?, rating=?, image_filename=?, buy_link=? WHERE id=?";
        return jdbc.update(sql,
                m.getName(), m.getCategory(), m.getSubstituteFor(),
                m.getCostPerUnit(), m.getUnit(), m.getEcoScore(),
                m.getStrength(), m.getDurability(), m.getEnvBenefit(),
                m.getAvailability(), m.getSupplier(), m.getRating(),
                m.getImageFilename(), m.getBuyLink(),
                m.getId()
        ) > 0;
    }
    public boolean delete(Long id) {
        String sql = "DELETE FROM materials WHERE id=?";
        return jdbc.update(sql, id) > 0;
    }
}
