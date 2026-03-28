package com.action.jwt;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Order(2)
public class RoleFilter implements GlobalFilter {

@Override
public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

String path = exchange.getRequest().getURI().getPath();

// allow public endpoints
if(path.startsWith("/auth") 
|| path.startsWith("/oauth2") 
|| path.startsWith("/login")) {
return chain.filter(exchange);
}

String role = exchange.getRequest().getHeaders().getFirst("role");

if(role == null){
exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
return exchange.getResponse().setComplete();
}

if("ADMIN".equals(role)){
return chain.filter(exchange);
}

if(path.startsWith("/user") && !"USER".equals(role)){

exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);

return exchange.getResponse().setComplete();

}



if(path.startsWith("/product") && !"STAFF".equals(role)){
exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
return exchange.getResponse().setComplete();
}

if(path.startsWith("/order/save")){
	return chain.filter(exchange);
}

if(path.startsWith("/order") && !("ADMIN".equals(role))){
exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
return exchange.getResponse().setComplete();
}

return chain.filter(exchange);
}
}