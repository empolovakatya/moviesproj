package ru.empolova.courseproj.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.empolova.courseproj.entity.User;
import ru.empolova.courseproj.repository.UserRepository;

import java.util.List;

/**
 * Аутентификация через нашу базу: Security спрашивает пользователя по email.
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + email);
        }
        // роли USER/ADMIN превращаем в права доступа Spring Security
        List<SimpleGrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .toList();
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),   // BCrypt-хэш из базы
                authorities);
    }
}