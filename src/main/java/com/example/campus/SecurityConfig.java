package com.example.campus;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/index.html", "/login.html", "/api/health").permitAll()
                .requestMatchers("/css/**", "/js/**").permitAll()

                // Admin-only endpoints and dashboard
                .requestMatchers("/admin-dashboard.html", "/api/admin/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/applications").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PATCH, "/api/applications/*/status").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/applications/placement/**", "/api/applications/status/**").hasRole("ADMIN")
                .requestMatchers("/api/students/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/placements/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/placements/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/placements/**").hasRole("ADMIN")

                // Student-only endpoints
                .requestMatchers("/student-dashboard.html").hasRole("STUDENT")
                .requestMatchers(HttpMethod.POST, "/api/applications", "/api/applications/apply").hasRole("STUDENT")
                .requestMatchers(HttpMethod.GET, "/api/applications/my", "/api/applications/student/**").hasRole("STUDENT")
                .requestMatchers(HttpMethod.GET, "/api/placements", "/api/placements/*").hasAnyRole("STUDENT", "ADMIN")

                .requestMatchers("/api/**").authenticated()
                .anyRequest().permitAll()
            )
            .formLogin(form -> form
                .loginPage("/login.html")
                .loginProcessingUrl("/login")
                .usernameParameter("email")
                .passwordParameter("password")
                .successHandler((request, response, authentication) -> {
                    boolean isAdmin = authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
                    response.sendRedirect(isAdmin
                            ? "/admin-dashboard.html"
                            : "/student-dashboard.html");
                })
                .failureUrl("/login.html?error")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login.html?logout")
                .permitAll()
            )
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
