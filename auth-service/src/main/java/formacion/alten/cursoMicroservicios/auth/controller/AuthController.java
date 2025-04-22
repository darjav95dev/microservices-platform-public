package formacion.alten.cursoMicroservicios.auth.controller;

import formacion.alten.cursoMicroservicios.auth.service.UserService;
import formacion.alten.cursoMicroservicios.auth.service.adapter.UserRequest;
import formacion.alten.cursoMicroservicios.auth.service.adapter.UserResponse;
import formacion.alten.cursoMicroservicios.auth.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController implements AuthAPI{

    private final UserService userService;
    private final JwtUtil jwtUtil;
    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }


    @Override
    public ResponseEntity<UserResponse> register(UserRequest user) {
        UserResponse userResponse = userService.registerUser(user);
        return ResponseEntity.ok(userResponse);
    }

    @Override
    public ResponseEntity<String> login(UserRequest user) throws Exception {
        String token = userService.authenticateUser(user).
                orElseThrow(() -> new RuntimeException("Invalid credentials"));
    return ResponseEntity.ok(token);
    }
}
