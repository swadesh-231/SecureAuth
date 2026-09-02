package com.secureauth.config;

import com.secureauth.entity.Role;
import com.secureauth.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RoleSeeder implements ApplicationRunner {
    private final RoleRepository roleRepository;

    @Override
    public void run(ApplicationArguments args) {
        List.of(Role.ROLE_USER, Role.ROLE_ADMIN).forEach(name -> {
            if (!roleRepository.existsByName(name)) {
                Role role = new Role();
                role.setName(name);
                roleRepository.save(role);
            }
        });
    }
}
