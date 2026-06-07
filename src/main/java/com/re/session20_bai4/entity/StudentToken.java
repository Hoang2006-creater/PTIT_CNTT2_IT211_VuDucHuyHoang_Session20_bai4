package com.re.session20_bai4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
public class StudentToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 1000)
    private String tokenString;

    private boolean revoked;

    private boolean expired;

    @ManyToOne
    private Student student;
}