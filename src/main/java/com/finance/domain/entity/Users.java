package com.finance.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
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
    @GeneratedValue(strategy = GenerationType.AUTO)
    public Long id;
    public String name;
    public String email;
    public String username;
    public String password_hash;
    @Enumerated(EnumType.STRING)
    public Role role;
    @Enumerated(EnumType.STRING)
    public Currency default_currency;
    public LocalDate created_at;
    public LocalDate updated_at;
}
