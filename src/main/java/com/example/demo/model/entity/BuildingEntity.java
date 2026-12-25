package com.example.demo.model.entity;

import org.attoparser.dom.Text;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.sql.Timestamp;

@Table(name = "buildings")
public class BuildingEntity {
    public static final String TABLE_NAME = "buildings";
    @Id
    @Column("id")
    private Long id;
    @Column("map_id")
    private Long mapId;
    @Column("name")
    private String name;
    @Column("mark")
    private String mark;
    @Column("scale")
    private int scale;
    @Column("created_at")
    private Timestamp createdAt;
    @Column("updated_at")
    private Timestamp updatedAt;
    @Column("deleted_at")
    private Timestamp deletedAt;

    public BuildingEntity() {
    }

    public BuildingEntity(Long id, Long mapId, String name, String mark, int scale, Timestamp createdAt, Timestamp updatedAt, Timestamp deletedAt) {
        this.id = id;
        this.mapId = mapId;
        this.name = name;
        this.mark = mark;
        this.scale = scale;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getMapId() {
        return mapId;
    }

    public String getName() {
        return name;
    }

    public String getMark() {
        return mark;
    }

    public int getScale() {
        return scale;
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

    public void setMapId(Long mapId) {
        this.mapId = mapId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public void setScale(int scale) {
        this.scale = scale;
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
