package com.example.demo.repository;

import com.example.demo.model.entity.BuildingEntity;
import com.example.demo.model.entity.RoadEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

public interface BuildingRepository {
    List<BuildingEntity> getAll(Long mapId);

    BuildingEntity getById(Long id, Long mapId);
}

@Repository
class BuildingRepositoryImpl implements BuildingRepository {
    private final JdbcTemplate jdbcTemplate;

    public BuildingRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<BuildingEntity> mapRowMapper = (rs, rowNum) -> {
        BuildingEntity building = new BuildingEntity();
        building.setId(rs.getLong("id"));
        if (rs.getObject("map_id") != null) {
            building.setMapId(rs.getLong("map_id"));
        }
        building.setName(rs.getString("name"));
        building.setMark(rs.getString("mark"));
        building.setScale(rs.getInt("scale"));
        building.setCreatedAt(Timestamp.valueOf(rs.getTimestamp("created_at").toLocalDateTime()));
        building.setUpdatedAt(Timestamp.valueOf(rs.getTimestamp("updated_at").toLocalDateTime()));
        if (rs.getObject("deleted_at") != null) {
            building.setDeletedAt(Timestamp.valueOf(rs.getTimestamp("deleted_at").toLocalDateTime()));
        }
        return building;
    };

    @Override
    public List<BuildingEntity> getAll(Long mapId) {
        String sql = "Select b.* from "
                + BuildingEntity.TABLE_NAME + " as b"
                + " where b.map_id = ? and b.deleted_at is null;";
        return jdbcTemplate.query(sql, mapRowMapper, mapId);
    }

    @Override
    public BuildingEntity getById(Long id, Long mapId) {
        String sql = "SELECT b.*"
                + " FROM " + BuildingEntity.TABLE_NAME + " As b"
                + " WHERE b.id = ? and b.map_id = ? and b.deleted_at is null;";
        return jdbcTemplate.queryForObject(sql, mapRowMapper, id, mapId);
    }

}
