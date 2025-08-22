package Control.Gastos.Personales.Security.Config;

import Control.Gastos.Personales.Security.Jwt.JwtAuthFilter;
import Control.Gastos.Personales.Services.Impl.JwtService;
import Control.Gastos.Personales.Services.Impl.UserServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final JwtService jwtService;
    private final UserServiceImpl userDetailsService;

    public SecurityConfig(JwtService jwtService, UserServiceImpl userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/api/users/login",
                                "/api/users/register"
                        ).permitAll()
                                // Rutas protegidas (requieren token JWT)
                                .requestMatchers("/api/bills/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")
                                .requestMatchers("/api/budget/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")
                                .requestMatchers("/api/categories/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")
                                .requestMatchers("/api/income/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")
                                .requestMatchers("/api/saving/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")
                                .requestMatchers("/api/users/**").hasAnyAuthority("ROLE_ADMIN")// ejemplo
                                .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter(), UsernamePasswordAuthenticationFilter.class);



        return http.build();
    }

    @Bean
    public JwtAuthFilter jwtAuthFilter() {
        return new JwtAuthFilter(jwtService, userDetailsService);
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
