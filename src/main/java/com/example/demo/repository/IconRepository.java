package com.example.demo.repository;

import com.example.demo.model.entity.IconEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

public interface IconRepository {
    List<IconEntity> getAll(Long mapId);

    IconEntity getById(Long id, Long mapId);
}


@Repository
class IconRepositoryImpl implements IconRepository {
    private final JdbcTemplate jdbcTemplate;

    public IconRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<IconEntity> mapRowMapper = (rs, rowNum) -> {
        IconEntity icon = new IconEntity();
        icon.setId(rs.getLong("id"));
        if (rs.getObject("map_id") != null) {
            icon.setMapId(rs.getLong("map_id"));
        }
        icon.setName(rs.getString("name"));
        icon.setMark(rs.getString("mark"));
        icon.setScale(rs.getInt("scale"));
        icon.setCreatedAt(Timestamp.valueOf(rs.getTimestamp("created_at").toLocalDateTime()));
        icon.setUpdatedAt(Timestamp.valueOf(rs.getTimestamp("updated_at").toLocalDateTime()));
        if (rs.getObject("deleted_at") != null) {
            icon.setDeletedAt(Timestamp.valueOf(rs.getTimestamp("deleted_at").toLocalDateTime()));
        }
        return icon;
    };

    @Override
    public List<IconEntity> getAll(Long mapId) {
        String sql = "Select i.* from "
                + IconEntity.TABLE_NAME + " as i"
                + " where i.map_id = ? and i.deleted_at is null;";
        return jdbcTemplate.query(sql, mapRowMapper, mapId);
    }

    @Override
    public IconEntity getById(Long id, Long mapId) {
        String sql = "SELECT i.*"
                + " FROM " + IconEntity.TABLE_NAME + " As i"
                + " WHERE i.id = ? and i.map_id = ? and i.deleted_at is null;";
        return jdbcTemplate.queryForObject(sql, mapRowMapper, id, mapId);
    }

}