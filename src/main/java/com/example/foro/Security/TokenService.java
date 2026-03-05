package com.example.foro.Security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Component;

@Component
public class TokenService {
    String secret_key = "mi_clave_super_secreta_123456";


    public String crearToken(String usuario){
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret_key);
            String token = JWT.create()
                    .withIssuer("auth0-user")
                    .withSubject(usuario)
                    .sign(algorithm);
            return token;
        } catch (JWTCreationException exception){
            return exception.getMessage();
        }
    }


    public String getSubject(String tokenJwt){
        try {
            var algorithm = Algorithm.HMAC256(secret_key);
            return  JWT.require(algorithm)
                    .withIssuer("auth0-user")
                    .build()
                    .verify(tokenJwt)
                    .getSubject();

        } catch (JWTVerificationException exception){
            return  exception.getMessage();
        }
    }
}
