package com.jackalcode.compliance.home.domain;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "residential_homes")
@Entity
public class ResidentialHome {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name")
    private String name;
}
