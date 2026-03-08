package com.sheen.userdemo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor  // Required by JPA/Hibernate
@AllArgsConstructor // Useful for creating objects
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    public static User create(String email, String password) {
        User user = new User();

        user.email = email;
        user.password = password;

        return user;
    }
}
