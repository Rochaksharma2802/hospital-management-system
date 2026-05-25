//package com.HospitalProj.HospitalManagement.security;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configurers.HttpBasicConfigurer;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//@EnableWebSecurity
//@RequiredArgsConstructor
//public class WebSecurityConfig {
//
//    private final JwtAuthFilter jwtAuthFilter;
//
//    private final PasswordEncoder encoder;
//
//    @Autowired
//    private UserDetailsService userDetailsService;
//
//    //beans created using @Bean annotation are by default singleton beans
//    @Bean
//    public SecurityFilterChain customFilter(HttpSecurity http) throws Exception {
//        return http
//                // 🔒 Disable CSRF protection since we're using JWT (stateless authentication)
//                .csrf(csrf -> csrf.disable())
//
//                // ⚙️ Set session management to stateless (no server-side sessions)
//                .sessionManagement(session ->
//                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//
//                // 🚦 Define authorization rules for different URL patterns
//                .authorizeHttpRequests(auth -> auth
//                        // ✅ Allow public access to these endpoints (no login required)
//                        .requestMatchers( "/auth/**").permitAll()
//
//                      /*
//                        // 🔐 Only users with role "Admin" can access /admin/**
//                        .requestMatchers("/admin/**").hasRole("Admin") // Note: roles are case-sensitive
//
//                        // 👨‍⚕️ Allow access to /doctors/** for users with role "Admin" or "Doctor"
//                       .requestMatchers("/doctors/**").hasAnyRole("Admin", "Doctor")
//
//                         */
//                        // 🔐 All other requests must be authenticated (logged in)
//                        .anyRequest().authenticated()
//                )
//                .formLogin(Customizer.withDefaults())
//
//                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
//                // 🛠️ Build the security filter chain
//                .build();
//
//        /*
//         * 📝 Uncomment this if you want to use Spring Security's default login form
//         * .formLogin(Customizer.withDefaults());
//         *
//         * Purpose: Enables a basic login form provided by Spring Security.
//         * Useful for testing or simple applications without custom login pages.
//         */
//    }
//
//    @Bean
//    public AuthenticationProvider authenticationProvider()
//    {
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//        provider.setPasswordEncoder(new BCryptPasswordEncoder());
//        provider.setUserDetailsService(userDetailsService);
//        return provider;
//    }
//
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception
//    {
//        return authenticationConfiguration.getAuthenticationManager();
//    }
//
//
//    //Defining InMemoryUserDetailsService
//
//    /*
//    @Bean
//     public UserDetailsService userDetailsService()
//    {
//        UserDetails user1 = User.withUsername("Rochak")
//                .password(encoder.encode("pass123"))
//                .roles("Admin")
//                .build();
//
//        UserDetails user2 = User.withUsername("DocSaheb")
//                .password(encoder.encode("doc123"))
//                .roles("Doctor")
//                .build();
//
//
//        return new InMemoryUserDetailsManager(user1,user2);
//    }
//
//     */
//
//
//
//}
