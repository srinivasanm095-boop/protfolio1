package com.portfolio.config;

import com.portfolio.entity.AdminUser;
import com.portfolio.repository.AdminUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.*;
import java.util.List;

@Configuration
public class SecurityConfig {
    @Bean SecurityFilterChain chain(HttpSecurity http) throws Exception {
        // CSRF is off because the API is stateless and uses no cookies.
        return http.csrf(c -> c.disable())
            .cors(Customizer.withDefaults())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(a -> a
                .requestMatchers(HttpMethod.GET, "/api/projects/**", "/api/skills/**", "/api/education/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/contact").permitAll()
                .requestMatchers("/error").permitAll()
                .anyRequest().hasRole("ADMIN"))
            .httpBasic(b -> b.authenticationEntryPoint((req, res, ex) -> res.sendError(401)))
            .build();
    }
    @Bean CorsConfigurationSource cors(@Value("${app.cors-origin}") String origin) {
        CorsConfiguration c = new CorsConfiguration();
        c.setAllowedOrigins(List.of(origin));
        c.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        c.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        UrlBasedCorsConfigurationSource s = new UrlBasedCorsConfigurationSource();
        s.registerCorsConfiguration("/**", c);
        return s;
    }
    @Bean PasswordEncoder encoder() { return new BCryptPasswordEncoder(); }
    @Bean UserDetailsService users(AdminUserRepository repo) {
        return name -> repo.findByUsername(name)
            .map(u -> User.withUsername(u.username).password(u.passwordHash).roles("ADMIN").build())
            .orElseThrow(() -> new UsernameNotFoundException(name));
    }
    /** Creates the first admin from environment variables. */
    @Bean CommandLineRunner seedAdmin(AdminUserRepository repo, PasswordEncoder enc,
            @Value("${app.admin.username}") String name, @Value("${app.admin.password}") String password) {
        return args -> {
            if (repo.count() > 0) return;
            if (password.length() < 8) throw new IllegalStateException("Set ADMIN_PASSWORD (at least 8 characters)");
            AdminUser u = new AdminUser();
            u.username = name;
            u.passwordHash = enc.encode(password);
            repo.save(u);
        };
    }
}
