package com.jackalcode.compliance.home.persistence;

import com.jackalcode.compliance.home.domain.ResidentialHome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ResidentialHomeRepository extends JpaRepository<ResidentialHome, UUID> {
}
