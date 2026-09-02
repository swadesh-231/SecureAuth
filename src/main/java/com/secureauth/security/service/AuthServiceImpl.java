package com.secureauth.security.service;

import com.secureauth.dto.RegisterRequest;
import com.secureauth.dto.RegisterResponse;
import com.secureauth.entity.Role;
import com.secureauth.entity.User;
import com.secureauth.exception.EmailAlreadyExistsException;
import com.secureauth.exception.RoleNotFoundException;
import com.secureauth.exception.UsernameAlreadyExistsException;
import com.secureauth.mapper.UserMapper;
import com.secureauth.repository.RoleRepository;
import com.secureauth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public RegisterResponse registerUser(RegisterRequest registerRequest) {
        RegisterRequest normalizedRequest = new RegisterRequest(
                registerRequest.username().trim(),
                registerRequest.email().trim().toLowerCase(),
                registerRequest.password()
        );
        if (userRepository.existsByUsername(normalizedRequest.username())) {
            throw new UsernameAlreadyExistsException(normalizedRequest.username());
        }
        if (userRepository.existsByEmail(normalizedRequest.email())) {
            throw new EmailAlreadyExistsException(normalizedRequest.email());
        }

        Role userRole = roleRepository.findByName(Role.ROLE_USER)
                .orElseThrow(() -> new RoleNotFoundException(Role.ROLE_USER));

        User user = userMapper.toEntity(normalizedRequest, passwordEncoder.encode(normalizedRequest.password()));
        user.setRoles(Set.of(userRole));

        return userMapper.toRegisterResponse(userRepository.save(user));
    }
}
