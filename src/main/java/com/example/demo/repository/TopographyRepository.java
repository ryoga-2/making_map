package com.example.demo.repository;

import com.example.demo.model.entity.TopographyEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

public interface TopographyRepository {

    List<TopographyEntity> getAll(Long mapId);

    TopographyEntity getById(Long id, Long mapId);
}

@Repository
class TopographyRepositoryImpl implements TopographyRepository {
    private final JdbcTemplate jdbcTemplate;

    public TopographyRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<TopographyEntity> mapRowMapper = (rs, rowNum) -> {
        TopographyEntity topography = new TopographyEntity();
        topography.setId(rs.getLong("id"));
        if (rs.getObject("map_id") != null) {
            topography.setMapId(rs.getLong("map_id"));
        }
        topography.setName(rs.getString("name"));
        topography.setGround(rs.getString("ground"));
        topography.setScale(rs.getInt("scale"));
        topography.setCreatedAt(Timestamp.valueOf(rs.getTimestamp("created_at").toLocalDateTime()));
        topography.setUpdatedAt(Timestamp.valueOf(rs.getTimestamp("updated_at").toLocalDateTime()));
        if (rs.getObject("deleted_at") != null) {
            topography.setDeletedAt(Timestamp.valueOf(rs.getTimestamp("deleted_at").toLocalDateTime()));
        }
        return topography;
    };

    @Override
    public List<TopographyEntity> getAll(Long mapId) {
        String sql = "Select t.* from "
                + TopographyEntity.TABLE_NAME + " as t"
                + " where t.map_id = ? and t.deleted_at is null;";
        return jdbcTemplate.query(sql, mapRowMapper, mapId);
    }

    @Override
    public TopographyEntity getById(Long id, Long mapId) {
        String sql = "SELECT t.*"
                + " FROM " + TopographyEntity.TABLE_NAME + " As t"
                + " WHERE t.id = ? and t.map_id = ? and t.deleted_at is null;";
        return jdbcTemplate.queryForObject(sql, mapRowMapper, id, mapId);
    }

}