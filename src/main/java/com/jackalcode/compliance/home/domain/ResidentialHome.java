package com.jackalcode.compliance.home.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Table(name = "residential_homes")
@Entity
@NoArgsConstructor
@Getter
public class ResidentialHome {

    @Id
    private UUID id;

    @Column(name = "name")
    private String name;

    private ResidentialHome(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public static ResidentialHome of(UUID id, String name) {
        return new ResidentialHome(id, name);
    }
}
