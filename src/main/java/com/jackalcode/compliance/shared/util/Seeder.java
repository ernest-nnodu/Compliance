package com.jackalcode.compliance.shared.util;

import com.jackalcode.compliance.home.domain.ResidentialHome;
import com.jackalcode.compliance.home.persistence.ResidentialHomeRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Profile("dev")
public class Seeder implements CommandLineRunner {

    private static final ResidentialHome TEMP_RESIDENTIAL_HOME =
            ResidentialHome.of(UUID.fromString("a9efc1b2-7e65-4dd2-9ea1-c39cf64a30bf"), "Green House");
    private static final ResidentialHome TEMP_RESIDENTIAL_HOME_2 =
            ResidentialHome.of(UUID.fromString("b9efc1b2-7e65-4dd2-9ea1-c39cf64a30bf"), "Blue House");

    private final EntityManager entityManager;
    private final ResidentialHomeRepository residentialHomeRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        if (repositoryNotEmpty()) {
            return;
        }

        seedHomes();
    }

    private boolean repositoryNotEmpty() {
        return residentialHomeRepository.count() > 0;
    }

    private void seedHomes() {
        entityManager.persist(TEMP_RESIDENTIAL_HOME);
        entityManager.persist(TEMP_RESIDENTIAL_HOME_2);
    }
}
