package com.spring.ecommercespringboot.security.jwt;

import com.spring.ecommercespringboot.security.services.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AuthTokenFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    private static final Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        logger.debug("AuthTokenFilter called for URI: {}" , request.getRequestURI());

        try{
            String jwt = parseJwt(request);
            if(jwt != null && jwtUtils.validateJwtToken(jwt)){
                String username = jwtUtils.getUSerNameFromToken(jwt);
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                // Creating authentication object to set it in the security context
                //This object tells spring security that user is authenticated
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                //Adds the extra request info like ip address,session ID,etc)
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                //It tells that user is authenticated for this request
                // and will apply @PreAuthorize, hasRole(...), etc.
                SecurityContextHolder.getContext().setAuthentication(authentication);
                logger.debug("Roles from JWT: {}" ,userDetails.getAuthorities());
            }

        } catch (Exception e){
            logger.error("Cannot set user authentication {}", e);
        }
        // this line means my custom processing is done and now pass
        // the request and response to the next filter in the chain
        filterChain.doFilter(request,response);

    }

    private String parseJwt(HttpServletRequest request) {
        String jwt = jwtUtils.getJwtFromCookies(request);
        logger.debug("AuthTokenFilter called for JWT: {}" , jwt);
        return jwt;
    }
}
// 1. It tells Spring Security who the user is and what they can do
//The Authentication object contains:
//Principal: The user (from UserDetails)
//Authorities: The roles or permissions (like ROLE_USER, ROLE_ADMIN)
//Authenticated: A flag saying this user is verified
//So this object becomes Spring Security's identity proof for the current request.
