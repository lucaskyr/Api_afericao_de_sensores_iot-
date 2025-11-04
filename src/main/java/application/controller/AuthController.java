package application.controller;

import application.security.JwtService;
import com.fasterxml.jackson.annotation.JsonAlias;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

record AuthRequest(
        @JsonAlias({"nomeDeUsuario", "username"}) String nomeDeUsuario,
        @JsonAlias({"senha", "password"}) String senha
) {}
record AuthResponse(String token) {}

@RestController
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // POST /auth -> returns JWT token
    @PostMapping("/auth")
    public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.nomeDeUsuario(), request.senha())
        );
        String token = jwtService.generateToken(auth.getName());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
