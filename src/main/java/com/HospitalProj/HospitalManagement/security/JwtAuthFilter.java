//package com.HospitalProj.HospitalManagement.security;
//
//
//import com.HospitalProj.HospitalManagement.Entity.User;
//import com.HospitalProj.HospitalManagement.repository.UserRepository;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//@Slf4j
//@RequiredArgsConstructor
//public class JwtAuthFilter extends OncePerRequestFilter {
//
//    private final UserRepository userRepository;// final keyword is necessary while using RequiredArgsContructor
//
//    private final AuthUtil authUtil;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        log.info("incoming request : {}" , request.getRequestURI());
//
//        final String requestTokenHeader = request.getHeader("Authorization");
//        if(requestTokenHeader==null || !requestTokenHeader.startsWith("Bearer"))
//        {
//            filterChain.doFilter(request,response);
//            return;
//        }
//
//        String Token = requestTokenHeader.split("Bearer ")[1];
//
//        String username = authUtil.getUsernameFromToken(Token);
//
//        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null)
//        {
//            User user = userRepository.findByUsername(username).orElseThrow();
//            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
//
//            SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
//
//        }
//
//        filterChain.doFilter(request,response);
//    }
//}
//
