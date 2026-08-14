package com.example.bankingiam.iam;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bankingiam.iam.dto.RegisterRequest;
import com.example.bankingiam.iam.dto.RegisterResponse;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(
            RegisterRequest request) {

        String username =
                request.username().trim().toLowerCase();

        if (userRepository.existsByUsername(username)) {
            throw new UsernameAlreadyExistsException(
                    username);
        }

        String passwordHash =
                passwordEncoder.encode(
                        request.password());

        User user = new User(
                username,
                passwordHash,
                UserRole.USER.name()
        );

        User saved = userRepository.save(user);

        return new RegisterResponse(
                saved.getId(),
                saved.getUsername(),
                saved.getRole(),
                saved.isEnabled(),
                saved.getCreatedAt()
        );
    }
}
