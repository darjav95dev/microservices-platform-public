package com.example.demo.shared.config;

//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@EnableWebSecurity
public class SecurityConfig {

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(AbstractHttpConfigurer::disable)
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers(
//                                "/swagger-ui/**",
//                                "/swagger-ui.html",
//                                "/v3/api-docs/**",
//                                "/internal/**" // Permitir acceso a rutas internas
//                        ).permitAll()
////                        .requestMatchers(HttpMethod.GET, "/api/v1/products/**" ).permitAll() // Permitir acceso a GET /api/v1/products/**
////                        .anyRequest().authenticated() // Requiere autenticación para cualquier otra solicitud
//                                .anyRequest().permitAll()
//                )
//                .oauth2ResourceServer(oauth2 -> oauth2
//                        .jwt(Customizer.withDefaults())); //Configura el servidor de recursos OAuth2 para usar JWT (JSON Web Tokens)
//        // para la autenticación. Customizer.withDefaults() aplica la configuración predeterminada para JWT.
//// es una forma de decir que tu microservicio products va a requerir auntentificacion a traves de jwt es decir le tienes que enviar un token en cualquier llamada
//        return http.build();
//    }
}
