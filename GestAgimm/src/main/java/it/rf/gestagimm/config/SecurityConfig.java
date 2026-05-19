package it.rf.gestagimm.config;

import java.io.IOException;
import java.util.Collection;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import it.rf.gestagimm.model.Operatore;
import it.rf.gestagimm.repository.OperatoreRepository;
import it.rf.gestagimm.service.CustomUserDetailsService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.DispatcherType;
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final OperatoreRepository operatoreRepository;

    public SecurityConfig(CustomUserDetailsService userDetailsService,
            OperatoreRepository operatoreRepository) {
        this.userDetailsService = userDetailsService;
        this.operatoreRepository = operatoreRepository;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
                .requestMatchers("/operatore/login", "/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
                .requestMatchers("/home", "/admin/home", "/inserimento", "/modifica", "/ricerca").hasRole("ADMIN")
                .requestMatchers("/operatore/**", "/api/**").hasAnyRole("ADMIN", "OPERATOR")
                .anyRequest().authenticated()
            ).httpBasic(Customizer.withDefaults())
            .formLogin(form -> form
                .loginPage("/operatore/login")
                .loginProcessingUrl("/operatore/login")
                .successHandler(authenticationSuccessHandler())
                .failureUrl("/operatore/login?error")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutRequestMatcher(request -> "/operatore/logout".equals(request.getServletPath()))
                .logoutSuccessUrl("/operatore/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {
        return new AuthenticationSuccessHandler() {
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                    Authentication authentication) throws IOException, ServletException {
                String username = authentication.getName();
                Operatore user = operatoreRepository.findByUsername(username);
                if (user != null) {
                    request.getSession().setAttribute("operatore", user);
                }

                boolean isAdmin = authentication.getAuthorities().stream()
                        .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));

                if (isAdmin) {
                    response.sendRedirect(request.getContextPath() + "/home");
                } else {
                    response.sendRedirect(request.getContextPath() + "/operatore/home");
                }
            }
        };
    }
}