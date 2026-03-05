package com.tourism.smarttourism.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data   // 🔥 This generates getters & setters automatically
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
}