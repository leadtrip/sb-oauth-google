package wood.mike.sboauthgoogle.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(registry -> {
                registry.requestMatchers("/").permitAll();
                registry.anyRequest().authenticated();
        })
        .oauth2Login(oauth -> {
            oauth.successHandler((request, response, success) -> {response.sendRedirect("/profile");});
        })
        .formLogin(Customizer.withDefaults())
        .build();
    }
}
