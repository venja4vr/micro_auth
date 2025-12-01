package com.mishirt.auth.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    private String firstName;
    private String lastName;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // ===== Constructores =====
    public User() {
    }

    public User(Long id, String username, String firstName, String lastName, String password, Role role) {
        this.id = id;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.role = role;
    }

    // ===== Getters y Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() { // usado en JwtService y AuthService/AuthApplication antiguos
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstName() { // usado en JwtService
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() { // usado en JwtService
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPassword() { // usado en AuthService
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() { // usado en JwtService
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    // ===== Builder manual para User.builder() =====

    public static Builder builder() { // esto satisface la llamada User.builder()
        return new Builder();
    }

    public static class Builder {
        private String username;
        private String firstName;
        private String lastName;
        private String password;
        private Role role;

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder role(Role role) {
            this.role = role;
            return this;
        }

        public User build() {
            User u = new User();
            u.setUsername(this.username);
            u.setFirstName(this.firstName);
            u.setLastName(this.lastName);
            u.setPassword(this.password);
            u.setRole(this.role);
            return u;
        }
    }
}
