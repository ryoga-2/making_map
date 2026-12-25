package com.example.demo.repository;

import com.example.demo.model.entity.MapEntity;
import com.example.demo.model.entity.UserEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

public interface MapRepository {

    List<MapEntity> getAll(Long userId);

    MapEntity getById(Long id, Long userId);
}

@Repository
class MapRepositoryImpl implements MapRepository {
    private final JdbcTemplate jdbcTemplate;

    public MapRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<MapEntity> mapRowMapper = new RowMapper<MapEntity>() {
        @Override
        public MapEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
            MapEntity map = new MapEntity();
            map.setId(rs.getLong("id"));
            if (rs.getObject("user_id") != null) {
                map.setUserId(rs.getLong("user_id"));
                UserEntity user = new UserEntity();
                user.setId(rs.getLong("user_id"));
                //map.setUser(user);
            }

            map.setThumbnail(rs.getString("thumbnail"));
            map.setName(rs.getString("name"));
            map.setComment(rs.getString("comment"));
            map.setMapOptions(rs.getString("map_options"));
            map.setPost(rs.getBoolean("post"));
            map.setCreatedAt(Timestamp.valueOf(rs.getTimestamp("created_at").toLocalDateTime()));
            map.setUpdatedAt(Timestamp.valueOf(rs.getTimestamp("updated_at").toLocalDateTime()));
            if (rs.getObject("deleted_at") != null) {
                map.setDeletedAt(Timestamp.valueOf(rs.getTimestamp("deleted_at").toLocalDateTime()));
            }
            return map;
        }
    };

    @Override
    public List<MapEntity> getAll(Long userId) {
        String sql = "SELECT m.* FROM "
                + MapEntity.TABLE_NAME
                + " as m"
                + " WHERE m.user_id = ? and m.deleted_at is null;";

        return jdbcTemplate.query(sql, mapRowMapper, userId);
    }

    @Override
    public MapEntity getById(Long id, Long userId) {
        String sql = "SELECT m.id as map_id, m.*,"
                + " m.name as map_name," + " u.id as user_id"
                + " FROM " + MapEntity.TABLE_NAME + " As m"
                + " left join topographies As t on t.map_id = m.id"
                + " left join roads As r on r.map_id = m.id"
                + " left join buildings As b on b.map_id = m.id"
                + " left join icons As i on i.map_id = m.id"
                + " left join users as u on u.id ="
                + " m.user_id WHERE m.id = ? and m.user_id = ? and m.deleted_at is null;";
        return jdbcTemplate.queryForObject(sql, mapRowMapper, id, userId);
    }
}

