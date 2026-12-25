package com.example.demo.model.entity;

import org.attoparser.dom.Text;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.sql.Timestamp;

@Table(name = "maps")
public class MapEntity {
    public static final String TABLE_NAME = "maps";
    @Id
    @Column("id")
    private Long id;
    @Column("user_id")
    private Long userId;
    @Column("thumbnail")
    private String thumbnail;
    @Column("name")
    private String name;
    @Column("comment")
    private String comment;
    @Column("map_options")
    private String mapOptions;
    @Column("post")
    private boolean post;
    @Column("created_at")
    private Timestamp createdAt;
    @Column("updated_at")
    private Timestamp updatedAt;
    @Column("deleted_at")
    private Timestamp deletedAt;

    public MapEntity() {
    }

    public MapEntity(Long id, Long userId, String thumbnail, String name, String comment, String mapOptions, boolean post, Timestamp createdAt, Timestamp updatedAt, Timestamp deletedAt) {
        this.id = id;
        this.userId = userId;
        this.thumbnail = thumbnail;
        this.name = name;
        this.comment = comment;
        this.mapOptions = mapOptions;
        this.post = post;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public String getName() {
        return name;
    }

    public String getComment() {
        return comment;
    }

    public String getMapOptions() {
        return mapOptions;
    }

    public boolean isPost() {
        return post;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public Timestamp getDeletedAt() {
        return deletedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setMapOptions(String mapOptions) {
        this.mapOptions = mapOptions;
    }

    public void setPost(boolean post) {
        this.post = post;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setDeletedAt(Timestamp deletedAt) {
        this.deletedAt = deletedAt;
    }

}
