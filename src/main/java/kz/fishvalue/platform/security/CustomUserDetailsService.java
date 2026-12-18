package kz.fishvalue.platform.security;
import kz.fishvalue.platform.entity.User;
import kz.fishvalue.platform.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    public CustomUserDetailsService(UserRepository userRepository) { this.userRepository = userRepository; }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User u = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден: " + email));
        return new org.springframework.security.core.userdetails.User(
            u.getEmail(), u.getPasswordHash(), Boolean.TRUE.equals(u.getActive()),
            true, true, true,
            List.of(new SimpleGrantedAuthority("ROLE_" + u.getRole().getName()))
        );
    }
}
