package formacion.alten.cursoMicroservicios.auth.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Key;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;

import static javax.crypto.Cipher.SECRET_KEY;

@Component
public class JwtUtil {

    // el secret se debe guardar correctamente en otra aplicacion que se este ejecutando
    // esta es la key secret de jwt que vemos en jwt.io para generar nuestros token de forma correcta
    // primero- codificar el payload y header
    // generar el key secret para obtener correctamente un token


//    private final Key key = Keys.hmacShaKeyFor("MkcrjDT7lZuCDudubIJL21NDLOIXn/RnFAuD4JHet0i/Sx69C8pk6B65I33EGAqt".getBytes(StandardCharsets.UTF_8));
// hemos quitado el key y hemos añadido el secret key porque para realziar la autentificacion por gateway al ser reactivo funciona distinto,
// si lo quisieramos hacer por microservicios se utiliza key y la clase que esta en el shared

    @Value("${spring.security.oauth2.resourceserver.jwt.private-key-location}")
    private String secretKey;
    private static final long EXPIRATION_TIME = 86400000; // 1 día en milisegundos

    public String generateToken(String username, String roles) throws Exception{

        // Leer el contenido del archivo PEM
        Path path = Paths.get(new URI(secretKey));
        String privateKeyPEM = Files.readString(path);

        System.out.println("publicKeyPEM " + privateKeyPEM);

        // Eliminar las etiquetas de inicio y fin de firma
        privateKeyPEM = privateKeyPEM.replace("-----BEGIN RSA PRIVATE KEY-----", "")
                .replace("-----END RSA PRIVATE KEY-----", "")
                .replaceAll("\\s", ""); // Eliminar espacios en blanco

        System.out.println("publicKeyPEMFINAL " + privateKeyPEM);
        //Autenticacion en Gateway
        byte[] decodedKey = Base64.getDecoder().decode(privateKeyPEM);

        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decodedKey);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PrivateKey privateKey = keyFactory.generatePrivate(keySpec);

        return Jwts.builder()
                .setSubject(username)
                 .claim("role", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(privateKey, SignatureAlgorithm.RS256)
                .compact();
    }


    //Autenticacion en Microservicio

    public String generateTokenMicroservice (String username, String roles) {

        return Jwts.builder()
                .setSubject(username)
                .claim("roles", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(Keys.hmacShaKeyFor("MkcrjDT7lZuCDudubIJL21NDLOIXn/RnFAuD4JHet0i/Sx69C8pk6B65I33EGAqt".getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256)
                .compact();
    }

//    public Claims validateToken (String token){
//        return Jwts.parserBuilder()
//                .setSigningKey(key)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
}
