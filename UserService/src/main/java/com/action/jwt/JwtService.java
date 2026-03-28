package com.action.jwt;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Service;



import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

public static final String SECRET =
"mysecretkeymysecretkeymysecretkeymysecretkey";

private Key getSignKey() {
return Keys.hmacShaKeyFor(SECRET.getBytes());
}

public String generatedToken(String email,String role,Integer userId) {

return Jwts.builder()
.setSubject(email)
.claim("role",role)
.claim("userId", userId)  
.setIssuedAt(new Date())
.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
.signWith(getSignKey(), SignatureAlgorithm.HS256) // FIXED
.compact();
}

}



//@Service
//public class JwtService {
//
//	public static final String SECRET= "mysecretkeymysecretkeymysecretkeymysecretkey";
//	
//	public String generatedToken(String email,String role) {
//		
//		return Jwts.builder()
//		.setSubject(email)
//		.claim("role",role)
//		  .setIssuedAt(new Date())
//          .setExpiration(
//                  new Date(System.currentTimeMillis() + 1000 * 60 * 60)
//          )
//          .signWith(SignatureAlgorithm.HS256, SECRET)
//          .compact();
//}
//   	
//	private Key getSignKey() {
//	    return Keys.hmacShaKeyFor(SECRET.getBytes());
//	}
//	
//}
