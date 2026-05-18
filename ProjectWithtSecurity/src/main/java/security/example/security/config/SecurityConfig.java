package security.example.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf
                .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
            )
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/hello", "/hi", "/csrf-token").permitAll()
                .requestMatchers("/ola").authenticated()
                .anyRequest().permitAll()
            )
            .httpBasic(Customizer.withDefaults())
            .formLogin(form -> form.disable());

        return http.build();
    }
}
/*
 * package security.example.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // For REST API testing in Postman, we usually disable CSRF.
            // Otherwise POST/PUT/DELETE requests may fail with 403.
            .csrf(csrf -> csrf.disable())

            // This block decides which URL is public, private, or role-based.
            .authorizeHttpRequests(auth -> auth

                // PUBLIC APIs - anyone can access without login
                .requestMatchers("/hello").permitAll()
                .requestMatchers("/open").permitAll()

                // PRIVATE API - user must be logged in
                .requestMatchers("/hi").authenticated()
                .requestMatchers("/profile").authenticated()

                // ROLE-BASED APIs - only specific roles can access
                .requestMatchers("/user").hasRole("USER")
                .requestMatchers("/admin").hasRole("ADMIN")

                // METHOD-BASED SECURITY EXAMPLE
                // GET /products -> public
                .requestMatchers(HttpMethod.GET, "/products").permitAll()

                // POST /products -> login required
                .requestMatchers(HttpMethod.POST, "/products").authenticated()

                // PUT /products -> login required
                .requestMatchers(HttpMethod.PUT, "/products").authenticated()

                // DELETE /products -> ADMIN only
                .requestMatchers(HttpMethod.DELETE, "/products").hasRole("ADMIN")

                // Anything not mentioned above will also require login.
                .anyRequest().authenticated()
            )

            // Enables Basic Authentication:
            // Username and password can be sent from Postman.
            .httpBasic(Customizer.withDefaults())

            // Disable Spring Boot default login form page.
            .formLogin(form -> form.disable());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        // {noop} means plain text password for learning/testing only.
        UserDetails user = User.withUsername("user")
                .password("{noop}user123")
                .roles("USER")
                .build();

        UserDetails admin = User.withUsername("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build();

        // These users are stored in memory only.
        // Useful for learning how security works.
        return new InMemoryUserDetailsManager(user, admin);
    }
}
 * */
 