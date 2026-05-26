package com.example.ecommerce_project.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="tb_users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Column(nullable = false, length = 200)
    private String username;

//    @Column(nullable = false, length = 10)
    private String gender;

//    @Column(nullable = false, length = 100, unique = true)
    private String email;

    private String password;

    private String role;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name="country_code",referencedColumnName = "code", nullable = true)//, nullable = false
    private Countries country;
}
