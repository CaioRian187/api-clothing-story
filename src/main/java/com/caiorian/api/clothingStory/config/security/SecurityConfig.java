package com.caiorian.api.clothingStory.config.security;

import io.swagger.v3.oas.models.PathItem;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .exceptionHandling( ex -> ex
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
                        .accessDeniedHandler( (request, response, accessDeniedException) -> {
                            response.setStatus(HttpStatus.FORBIDDEN.value());
                        })
                )

                .authorizeHttpRequests( auth -> auth
                        .requestMatchers(HttpMethod.POST,"/auth/**").permitAll()
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-ui.html").permitAll()

                        .requestMatchers(HttpMethod.GET, "/produtos/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/produtos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,"/produtos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,"/produtos/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/usuario/findAllUsuarios").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/usuario/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/usuario/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/usuario/**").permitAll()

                        .requestMatchers(HttpMethod.GET, "/itemPedido/findAllItemPedido/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/itemPedido/create/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/itemPedido/findAllByPedidoId/**").permitAll()

                        .requestMatchers(HttpMethod.PUT, "/pedido/confirmDeliveredPedido/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/pedido/confirmPayPedido/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/pedido/sendPedido/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/pedido/findAllPedidos/**").hasRole("ADMIN")


                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }


    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration){
        return authenticationConfiguration.getAuthenticationManager();
    }
}
