package com.example.demo.model.entity;

import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.sql.Timestamp;

@Table(name = "users")
public class UserEntity {
    public static final String TABLE_NAME = "users";
    @Column("id")
    private Long id;
    @Column("email")
    private String email;
    @Column("username")
    private String username;
    @Column("password")
    private String password;
    @Column("role")
    private byte role;
    @Column("one_time_token")
    private String oneTimeToken;
    @Column("one_time_expiry")
    private String oneTimeExpiry;
    @Column("created_at")
    private Timestamp createdAt;
    @Column("updated_at")
    private Timestamp updatedAt;
    @Column("deleted_at")
    private Timestamp deletedAt;

    public UserEntity() {
    }

    public UserEntity(Long id, String email, String username, String password, byte role, String oneTimeToken, String oneTimeExpiry, Timestamp createdAt, Timestamp updatedAt, Timestamp deletedAt) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.oneTimeToken = oneTimeToken;
        this.oneTimeExpiry = oneTimeExpiry;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public byte getRole() {
        return role;
    }

    public String getOneTimeToken() {
        return oneTimeToken;
    }

    public String getOneTimeExpiry() {
        return oneTimeExpiry;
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

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(byte role) {
        this.role = role;
    }

    public void setOneTimeToken(String oneTimeToken) {
        this.oneTimeToken = oneTimeToken;
    }

    public void setOneTimeExpiry(String oneTimeExpiry) {
        this.oneTimeExpiry = oneTimeExpiry;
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
