package com.example.finalproj_sd1.config;

import com.example.finalproj_sd1.entity.AppUser;
import com.example.finalproj_sd1.repository.AppUserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final Set<String> ALLOWED_METHODS = Set.of("GET", "POST");

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public OncePerRequestFilter allowedMethodsFilter() {
        return new OncePerRequestFilter() {
            @Override
            protected void doFilterInternal(HttpServletRequest request,
                                            HttpServletResponse response,
                                            FilterChain filterChain) throws ServletException, IOException {
                String method = request.getMethod();
                if (method == null || !ALLOWED_METHODS.contains(method.toUpperCase())) {
                    response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED); // 405
                    response.setContentType("application/json");
                    response.getWriter().write("{\"error\":\"Method Not Allowed\",\"message\":\"Only GET and POST requests are allowed.\"}");
                    return;
                }
                filterChain.doFilter(request, response);
            }
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, OncePerRequestFilter allowedMethodsFilter) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .addFilterBefore(allowedMethodsFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/BookWebCATC.html",
                                "/BookWebCATC_LoginView.html",
                                "/login",
                                "/images/**",
                                "/css/**",
                                "/js/**",
                                "/error"
                        ).permitAll()
                        .requestMatchers("/BookWebCATC_Librariandashboard.html").hasRole("LIBRARIAN")
                        .requestMatchers("/BookWebCATC_Studentdashboard.html").hasRole("STUDENT")

                        // Block POST on static HTML pages
                        .requestMatchers(HttpMethod.POST, "/*.html", "/**/*.html").denyAll()

                        // Read endpoints (authenticated students & librarians)
                        .requestMatchers(HttpMethod.GET, "/api/books/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/me").authenticated()

                        // Write endpoints -> LIBRARIAN only
                        .requestMatchers(HttpMethod.POST, "/api/books/**").hasRole("LIBRARIAN")
                        .requestMatchers("/api/users/**", "/api/students/**").hasRole("LIBRARIAN")

                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .formLogin(form -> form
                        .loginPage("/BookWebCATC_LoginView.html")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/login-redirect", true)
                        .failureUrl("/BookWebCATC_LoginView.html?error=true")
                        .permitAll()
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((req, res, authEx) -> {
                            if (req.getRequestURI().startsWith("/api/")) {
                                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                                res.setContentType("application/json");
                                res.getWriter().write("{\"error\":\"Unauthorized\",\"message\":\"Authentication is required.\"}");
                            } else {
                                res.sendRedirect("/BookWebCATC_LoginView.html");
                            }
                        })
                        .accessDeniedHandler((req, res, accessDeniedEx) -> {
                            res.setStatus(HttpServletResponse.SC_FORBIDDEN);
                            res.setContentType("application/json");
                            res.getWriter().write("{\"error\":\"Forbidden\",\"message\":\"You do not have permission to perform this action.\"}");
                        })
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/BookWebCATC_LoginView.html?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public CommandLineRunner seedUsers(AppUserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("librarian").isEmpty()) {
                repo.save(new AppUser("librarian", encoder.encode("LIB-111-222"), "LIBRARIAN", "Engr.Jerelle Flores"));
            }
            if (repo.findByUsername("jaylauro").isEmpty()) {
                repo.save(new AppUser("jaylauro", encoder.encode("C24-000111"), "STUDENT", "Jay Lauro Basquiñas"));
            }
            if (repo.findByUsername("seanbaliza").isEmpty()) {
                repo.save(new AppUser("seanbaliza", encoder.encode("C24-000222"), "STUDENT", "Sean Rashid Baliza"));
            }
            if (repo.findByUsername("jadebernal").isEmpty()) {
                repo.save(new AppUser("jadebernal", encoder.encode("C24-000333"), "STUDENT", "Jade Bernal"));
            }
            if (repo.findByUsername("braynorbigo").isEmpty()) {
                repo.save(new AppUser("braynorbigo", encoder.encode("C24-000444"), "STUDENT", "Brayn Orbigo"));
            }
        };
    }
}