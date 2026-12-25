package com.example.demo.repository;

import com.example.demo.model.entity.FavoriteEntity;
import com.example.demo.model.entity.UserEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

public interface FavoriteRepository {
    List<FavoriteEntity> getAll(Long userId, Long mapId);

    FavoriteEntity getById(Long id, Long userId, Long mapId);
}

@Repository
class FavoriteRepositoryImpl implements FavoriteRepository {
    private final JdbcTemplate jdbcTemplate;

    public FavoriteRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<FavoriteEntity> mapRowMapper = (rs, rowNum) -> {
        FavoriteEntity favorite = new FavoriteEntity();
        favorite.setId(rs.getLong("id"));
        if (rs.getObject("user_id") != null) {
            favorite.setUserId(rs.getLong("user_id"));
            UserEntity user = new UserEntity();
            user.setId(rs.getLong("user_id"));
            //map.setUser(user);
        }
        if (rs.getObject("map_id") != null) {
            favorite.setMapId(rs.getLong("map_id"));
        }
        favorite.setCreatedAt(Timestamp.valueOf(rs.getTimestamp("created_at").toLocalDateTime()));
        favorite.setUpdatedAt(Timestamp.valueOf(rs.getTimestamp("updated_at").toLocalDateTime()));
        if (rs.getObject("deleted_at") != null) {
            favorite.setDeletedAt(Timestamp.valueOf(rs.getTimestamp("deleted_at").toLocalDateTime()));
        }
        return favorite;
    };

    @Override
    public List<FavoriteEntity> getAll(Long userId, Long mapId) {
        String sql = "Select f.* from "
                + FavoriteEntity.TABLE_NAME + " as f"
                + " where f.user_id = ? and f.map_id = ? and f.deleted_at is null;";
        return jdbcTemplate.query(sql, mapRowMapper, userId, mapId);
    }

    @Override
    public FavoriteEntity getById(Long id, Long userId, Long mapId) {
        String sql = "SELECT f.*"
                + " FROM " + FavoriteEntity.TABLE_NAME + " As f"
                + " WHERE f.id = ? and f.user_id = ? and f.map_id = ? and f.deleted_at is null;";
        return jdbcTemplate.queryForObject(sql, mapRowMapper, id, userId, mapId);
    }

}
