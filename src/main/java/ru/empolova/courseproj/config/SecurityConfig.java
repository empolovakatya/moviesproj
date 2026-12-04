package ru.empolova.courseproj.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Конфигурация Spring Security: правила доступа, форма входа, выход,
 * кодировщик паролей BCrypt.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /** Кодировщик паролей: им пользуется и UserService (сохранение),
     и Security (сверка при входе) */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /** Какие страницы кому открыты и как устроен вход/выход */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // открытые всем страницы: главная, регистрация, вход
                        .requestMatchers("/", "/index", "/register", "/login",
                                "/register/save").permitAll()
                        // все остальные (/list, /addStudentForm, /users, ...) — только вошедшим
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")          // своя форма входа
                        .permitAll()
                        .defaultSuccessUrl("/list", true))  // после входа — к студентам
                .logout(logout -> logout
                        .logoutUrl("/logout")               // адрес выхода
                        .logoutSuccessUrl("/login?logout")  // после выхода — форма логина
                        .permitAll());
        return http.build();
    }
}