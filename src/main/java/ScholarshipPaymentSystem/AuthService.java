
package ScholarshipPaymentSystem;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AppUserRepository repository,
            PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser register(AppUser user) {

        if (repository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (!user.getRole().equals("STUDENT")
                && !user.getRole().equals("ADMIN")) {
            throw new RuntimeException("Invalid user role");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword()));

        return repository.save(user);
    }
}

