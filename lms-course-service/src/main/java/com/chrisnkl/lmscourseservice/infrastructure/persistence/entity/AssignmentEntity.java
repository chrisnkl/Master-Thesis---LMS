package com.chrisnkl.lmscourseservice.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "assignments")
public class AssignmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;


}
