package com.example.library.config;

import com.example.library.entity.AppUser;
import com.example.library.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createUserIfMissing("admin", "admin", Set.of("ROLE_ADMIN", "ROLE_USER"));
        createUserIfMissing("user", "user", Set.of("ROLE_USER"));
    }

    private void createUserIfMissing(String username, String password, Set<String> roles) {
        if (userRepository.findByUsername(username).isPresent()) return;
        AppUser user = new AppUser();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRoles(roles);
        user.setEnabled(true);
        userRepository.save(user);
    }
}
