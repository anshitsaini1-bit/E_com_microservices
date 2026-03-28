package com.action.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import io.jsonwebtoken.Claims;
import reactor.core.publisher.Mono;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;

@Component
@Order(1)
public class JwtFilter implements GlobalFilter {

@Autowired
private JwtUtil jwtUtil;

@Override
public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

if(authHeader == null || !authHeader.startsWith("Bearer ")){
return chain.filter(exchange);
}

String token = authHeader.substring(7);
Claims claims = jwtUtil.validateToken(token);
String role = claims.get("role", String.class);
Integer userId = claims.get("userId", Integer.class);

ServerWebExchange modifiedExchange = exchange.mutate()
.request(r -> r
.header("role", role)
.header("userId", String.valueOf(userId))
)
.build();

return chain.filter(modifiedExchange);

}
}