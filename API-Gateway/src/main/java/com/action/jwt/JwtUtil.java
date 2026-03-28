package com.action.jwt;

import java.security.Key;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

private final String SECRET =
"mysecretkeymysecretkeymysecretkeymysecretkey";

private Key getSignKey(){
return Keys.hmacShaKeyFor(SECRET.getBytes());
}

public Claims validateToken(String token){

return Jwts.parserBuilder()
.setSigningKey(getSignKey())
.build()
.parseClaimsJws(token)
.getBody();

}

}