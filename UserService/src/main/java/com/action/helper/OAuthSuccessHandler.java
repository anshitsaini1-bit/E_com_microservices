package com.action.helper;

import java.io.IOException;


import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.action.entity.User;
import com.action.jwt.JwtService;
import com.action.repository.UserRepo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuthSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

	
	@Autowired
	JwtService jwtService;
	
	@Autowired
	UserRepo userRepo ;
	
	@Override
	public void onAuthenticationSuccess(
			HttpServletRequest request,
			HttpServletResponse response,
			Authentication authentication) throws IOException {
		OAuth2User oAuthUser = (OAuth2User) authentication.getPrincipal();
		

    String email = oAuthUser.getAttribute("email");
    String name = oAuthUser.getAttribute("name");
		
    User user = userRepo.findByEmail(email);

          if(user == null){

               user = new User();
              user.setEmail(email);
                user.setName(name);
                 user.setProvider("GOOGLE");
                 user.setRole("USER");

                 userRepo.save(user);
                  }

                  String token = jwtService.generatedToken(
                    user.getEmail(),
                  user.getRole(),user.getId()
                      );

                 response.setContentType("application/json");
                 response.getWriter().write(token);
      }
			
	
	
	
	
}
