package com.example.demo.shared.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import javax.crypto.spec.SecretKeySpec;

@Configuration
public class JwtDecoderConfig {

    // Todo lo que esta en el shared relacionado con Autentificacion seria para ponerlo en los microservicios
    //  Ahora activa autentificacion por gateway

    @Value("${spring.security.oauth2.resourceserver.jwt.secret}")
    String key;
    @Bean
    public JwtDecoder jwtDecoder() {

        // Replace with your actual secret key this is just an example
        byte[] keyBytes = key.getBytes();
        return NimbusJwtDecoder
                .withSecretKey(new SecretKeySpec(keyBytes, "HmacSHA256"))
                .build();
    }
}

