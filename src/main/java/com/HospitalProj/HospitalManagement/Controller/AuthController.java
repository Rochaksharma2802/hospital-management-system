//package com.HospitalProj.HospitalManagement.Controller;
//
//import com.HospitalProj.HospitalManagement.dto.LoginRequestDTO;
//import com.HospitalProj.HospitalManagement.dto.LoginResponseDTO;
//import com.HospitalProj.HospitalManagement.dto.SignupResponseDTO;
//import com.HospitalProj.HospitalManagement.security.AuthService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/auth")
//@RequiredArgsConstructor
//public class AuthController {
//
//    private final AuthService authService;
//
//    //To include Valid annotation you have to include depenedencies in
//    //pom XML one API which provides the implementation for valid and one actual
//    // implementation of that API
//
//    @PostMapping("/login")
//    public LoginResponseDTO login(@RequestBody LoginRequestDTO loginRequestDTO) {
//        return authService.login(loginRequestDTO);
//    }
//
//    @PostMapping("/signup")
//    public SignupResponseDTO signup(@RequestBody LoginRequestDTO signupRequestDTO)
//    {
//        return authService.signup(signupRequestDTO);
//    }
//}
