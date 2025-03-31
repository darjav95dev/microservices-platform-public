package formacion.alten.cursoMicroservicios.auth.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // el secret se debe guardar correctamente en otra aplicacion que se este ejecutando
    // esta es la key secret de jwt que vemos en jwt.io para generar nuestros token de forma correcta
    // primero- codificar el payload y header
    // generar el key secret para obtener correctamente un token
    private final Key key = Keys.hmacShaKeyFor("MkcrjDT7lZuCDudubIJL21NDLOIXn/RnFAuD4JHet0i/Sx69C8pk6B65I33EGAqt".getBytes(StandardCharsets.UTF_8));

    private static final long EXPIRATION_TIME = 86400000;

    public String generateToken(String username, String roles) {
        return Jwts.builder()
                .setSubject(username)
                .claim("roles", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims validateToken (String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
