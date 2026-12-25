package com.finance.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Users {
    public enum Role {
        ACTIVE, INACTIVE
    }
    public enum Currency {
        USD, SEK, INR
    }

    @Id
    public Long id;
    public String name;
    public String email;
    public String password_hash;
    @Enumerated(EnumType.STRING)
    public Role role;
    @Enumerated(EnumType.STRING)
    public Currency default_currency;
    public Date created_at;
    public Date updated_at;
}
