package com.example.demo.repository;

import com.example.demo.model.entity.IconEntity;
import com.example.demo.model.entity.RoadEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

public interface RoadRepository {

    List<RoadEntity> getAll(Long mapId);

    RoadEntity getById(Long id, Long mapId);
}

@Repository
class RoadRepositoryImpl implements RoadRepository {
    private final JdbcTemplate jdbcTemplate;

    public RoadRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<RoadEntity> mapRowMapper = (rs, rowNum) -> {
        RoadEntity road = new RoadEntity();
        road.setId(rs.getLong("id"));
        if (rs.getObject("map_id") != null) {
            road.setMapId(rs.getLong("map_id"));
        }
        road.setName(rs.getString("name"));
        road.setRoad(rs.getString("road"));
        road.setScale(rs.getInt("scale"));
        road.setCreatedAt(Timestamp.valueOf(rs.getTimestamp("created_at").toLocalDateTime()));
        road.setUpdatedAt(Timestamp.valueOf(rs.getTimestamp("updated_at").toLocalDateTime()));
        if (rs.getObject("deleted_at") != null) {
            road.setDeletedAt(Timestamp.valueOf(rs.getTimestamp("deleted_at").toLocalDateTime()));
        }
        return road;
    };

    @Override
    public List<RoadEntity> getAll(Long mapId) {
        String sql = "Select r.* from "
                + RoadEntity.TABLE_NAME + " as r"
                + " where r.map_id = ? and r.deleted_at is null;";
        return jdbcTemplate.query(sql, mapRowMapper, mapId);
    }

    @Override
    public RoadEntity getById(Long id, Long mapId) {
        String sql = "SELECT r.*"
                + " FROM " + RoadEntity.TABLE_NAME + " As r"
                + " WHERE r.id = ? and r.map_id = ? and r.deleted_at is null;";
        return jdbcTemplate.queryForObject(sql, mapRowMapper, id, mapId);
    }

}

