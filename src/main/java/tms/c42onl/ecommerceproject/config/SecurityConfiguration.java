package tms.c42onl.ecommerceproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain configure(HttpSecurity httpSecurity) {
        return httpSecurity
                .authorizeHttpRequests(a -> a
                        .requestMatchers("/", "/account/reg")
                        .permitAll()
                        .requestMatchers(HttpMethod.POST, "/account/delete")
                        .authenticated()
                        .requestMatchers(HttpMethod.GET, "/account")
                        .authenticated())
                .formLogin(l -> l
                        .loginPage("/login")
                        .defaultSuccessUrl("/account")
                        .permitAll())
                .logout(l -> l
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login")
                        .permitAll())
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
