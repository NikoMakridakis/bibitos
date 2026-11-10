
package tech.makridakis.bibitos.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import tech.makridakis.bibitos.infrastructure.adapters.secondary.persistence.jpa.repository.EmployeeRepository;

import javax.sql.DataSource;

@Configuration
public class SecurityConfiguration {

    @Bean
    public UserDetailsService userDetailsService(EmployeeRepository employeeRepo) {
        return email -> employeeRepo.findByEmail(email)
                .map(emp -> User.builder()
                        .username(emp.getEmail())
                        .password(emp.getPassword())
                        .disabled(!emp.isEnabled())
                        .authorities(emp.getRoles().toArray(String[]::new))
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("User nicht gefunden: " + email));
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(authorizeRequests ->
                    authorizeRequests
                            .requestMatchers(HttpMethod.GET, "/api/employee/**").hasRole("EMPLOYEE")
                            .requestMatchers(HttpMethod.PUT, "/api/employee/**").hasRole("MANAGER")
                            .requestMatchers(HttpMethod.POST, "/api/employee/**").hasRole("MANAGER")
                            .requestMatchers(HttpMethod.DELETE, "/api/employee/**").hasRole("ADMIN")
        );

        return http.build();
    }
}
