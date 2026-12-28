package com.warrantywise.backend.user;

import com.warrantywise.backend.user.entity.AppUser;
import com.warrantywise.backend.user.entity.Role;
import com.warrantywise.backend.user.entity.UserStatus;
import com.warrantywise.backend.user.repository.AppUserRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AppUserRepositoryTest {

    @Autowired
    private AppUserRepository appUserRepository;

    @Test
    void shouldSaveAndFindUser() {

        AppUser user = new AppUser();

        user.setName("Test Customer");
        user.setEmail("test@warrantywise.com");
        user.setPasswordHash("temporary-hash");
        user.setRole(Role.CUSTOMER);
        user.setStatus(UserStatus.ACTIVE);

        AppUser savedUser = appUserRepository.save(user);

        assertNotNull(savedUser.getId());

        AppUser foundUser = appUserRepository
                .findByEmail("test@warrantywise.com")
                .orElseThrow();

        assertEquals("Test Customer", foundUser.getName());
    }
}