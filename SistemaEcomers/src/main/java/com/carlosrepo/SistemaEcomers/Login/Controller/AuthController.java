package com.carlosrepo.SistemaEcomers.Login.Controller;

import com.carlosrepo.SistemaEcomers.Login.Dtos.LoginRequestDTO;
import com.carlosrepo.SistemaEcomers.Login.Dtos.LoginResponseDTO;
import com.carlosrepo.SistemaEcomers.Login.Jwt.JwtUtil;
import com.carlosrepo.SistemaEcomers.Login.Service.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO dto) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(), dto.getPassword()
                )
        );

        CustomUserDetails user = (CustomUserDetails) auth.getPrincipal();
        String token = jwtUtil.generateToken(user);

        return new LoginResponseDTO(token);
    }
}
