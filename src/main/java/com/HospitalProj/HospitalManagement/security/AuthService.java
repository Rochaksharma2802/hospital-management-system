//package com.HospitalProj.HospitalManagement.security;
//
//import com.HospitalProj.HospitalManagement.Entity.User;
//import com.HospitalProj.HospitalManagement.dto.LoginRequestDTO;
//import com.HospitalProj.HospitalManagement.dto.LoginResponseDTO;
//import com.HospitalProj.HospitalManagement.dto.SignupResponseDTO;
//import com.HospitalProj.HospitalManagement.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//
//
//@Service
//@RequiredArgsConstructor
//public class AuthService {
//
//    private final PasswordEncoder passwordEncoder;
//
//    private final UserRepository userRepository;
//
//    private final AuthUtil authUtil;
//
//    private final CustomUserDetailService customUserDetailService;
//
//    private final AuthenticationManager authenticationManager;
//
//    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
//
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(),loginRequestDTO.getPassword())
//        );
//
//        User user = (User) authentication.getPrincipal();
//
//        String token = authUtil.generateAccessToken(user);
//
//        return new LoginResponseDTO(token, user.getId());
//    }
//
//    public SignupResponseDTO signup(LoginRequestDTO signupRequestDTO)
//    {
//        System.out.println("Signup request received for: " + signupRequestDTO.getUsername());
//        User user = userRepository.findByUsername(signupRequestDTO.getUsername()).orElse(null);
//
//        if(user!=null)
//        {
//            throw new BadCredentialsException("User already Exists");
//        }
//
//        User newUser = new User();
//        newUser.setUsername(signupRequestDTO.getUsername());
//        newUser.setPassword(passwordEncoder.encode(signupRequestDTO.getPassword()));
//         userRepository.save(newUser);
//
//         return new SignupResponseDTO(newUser.getId(),newUser.getUsername());
//
//    }
//}
//
