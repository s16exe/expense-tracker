package in.subramanyachar.expense_tracker_backend.security.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String JWT_SECRET;

    @Value("${jwt.expiration}")
    private long EXPIRATION;


    SecretKey secretKey(){
        return Keys.hmacShaKeyFor(JWT_SECRET.getBytes());
    }

    public String generateToken(String email){
        try{

            return Jwts
                    .builder()
                    .signWith(secretKey())
                    .subject(email)
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                    .claim("hello", "world")
                    .compact();
        }
        catch (JwtException e){
            return "error occured";
        }

    }


    String extractEmail(String token){

        try{
            String email = Jwts
                    .parser()
                    .verifyWith(secretKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();

            return email;
        }catch (JwtException e){
            return null;
        }
    }

    private boolean validateToken(String token, UserDetails userDetails){
        try{
            String email = extractEmail(token);
            return email.equals(userDetails.getUsername());
        }
        catch (JwtException e) {
            throw new RuntimeException(e);
        }
    }
}
