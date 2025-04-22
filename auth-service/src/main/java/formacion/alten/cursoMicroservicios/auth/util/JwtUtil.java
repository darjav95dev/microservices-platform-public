package formacion.alten.cursoMicroservicios.auth.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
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

//    @Value("${spring.security.oauth2.resourceserver.jwt.private-key}")
//    private String secretKey;
    private static final long EXPIRATION_TIME = 86400000; // 1 día en milisegundos

    public String generateToken(String username, String roles) throws Exception{

        String secretKey = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDCLVFL9B8Omw7UzXaxTY1Y7Nokj1zhfM1fO2ykS0lxdt2R+jrv8uVBTtoxUFI3UOoyBwFO5ztlJGDo"
                + "s+23j8XwLEBZqfCN7VwjTIk5nCQACvZ7L70Wgh+vTIT0eXxpKoKdLanT7IJgAZQl/cD717DRtTLvawaYEOAF2tW4o5PXXLNKydW5l/NBNUb9wunVq8U4TshxDIUluVGJ"
                + "CHWwSv/WCstEzCz75TzsuYeOsYx3hP70qaMunTRAXayhBNLUT9i1vo2DaQyO5UWVtubEOx/6vpWyMmYU4oAgjp4vsVjZrc95kWSPE7sdZEf085SAR2W3hOJEYFwvNMIG"
                + "wKMqWEWDAgMBAAECggEAGbDjQ7hd75HGaZNxs829+NkFl7a8JD1d8s6q9iXb5r5CXJEOATdS68wiBEpLRnRXOB1DKAxiCGTCyaccuZ+1IazJKtPYNv8DpMv4j/2/qZ3J"
                + "tMzBKNw4kvn90VbNhiCQvXkQMjDlowwybMBhKzEDfQuLXK/9ZFs/OKcWheJmqiSnrpzaKsS4x8wdCzoZ3xMtU09ICmCDRBOA8xkULdwSf3wmArXcshg0T/pS6Yg1ELXX"
                + "wWscIC/O+oAFPV/VSAgKB/M4v0PbU4nqzqYwgiYj9XU0NJbOn/Md+Z7RRWHIou/gPjNB7A0Dx9sF4UqKVODl8ZBpLtHI2Xdjtg5K7VyBcQKBgQDnO58EGtqdenUGLGQY"
                + "cBM3jvk0ypzLOtcHqpScW5ccoDztCQg1sR1Aj4H/m6Xzqoyb4vB48QmvYHuhre5BlPo1qYKcDL0eofau4XUxZN6ipaa/KybuKaaAqltTFrHJliX6v1DgRUhHaSHXem14"
                + "EuWDi/KF20MicIee5f5Ffk4KSwKBgQDW+aDzHHRswo/POunQCJhGnPIo/bi/t18z2yUhbfexYyIsU+ttW9G/Ai0zdPIwWSbI1GgTrPiacn9paes8m2FEdESpYcBA9skk"
                + "ddBr4MYm1v4acCnfHIRc2lnTMi4tT/l2XhgBsiIjdmnF0oWIHgue1682je5hmCuci7k2zK4uqQKBgA/ElApenmvArvw1yLmV4umV+U5tRpXhNEqUij/DSyGrl5v+Uq3+"
                + "nuUJJC8++OkNxzrWFdnZbfSkmqmix613MDy6i2qCv9634q94Nlqg60GiFCXTFnuFIZKCi2m2EXeSopJfu28fqlccRy9/bLmUaEw5Hdec5Q4TKFxgiJ9Khp3TAoGBALYd"
                + "LSMmpN6KCEgW8YJB9bZEOMVPA5auImGMsazbOu00PPvub8/p7ArzLhWcaZtZuwiBIFYiv0wf2R4VE6n5O3JBSPVxEOw35HgVsmXhOhwnH4aIJICU6PC8LUJEDWhnir6i"
                + "wZWWMWN3ae2jBWolgdSjhRQjMqHMxo1MtK/ev2RZAoGBAMMmhqM2I/O8K0cGPU0Am3XZOXeWxar1oJC4645+SoGbFiYukj0IcWmQZG/Fp6SgjOl+3f3ol0qk+yE4ZmRy"
                + "EhC26jQmoz+0dzomCpxepPHuG8Lev+sbfspjyG7NBx/fXPCJygbIdXMkXFsi/iJqRVSjyellgryjrnDBGi/sS4o1";
        //Autenticacion en Gateway
        byte[] decodedKey = Base64.getDecoder().decode(secretKey);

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
