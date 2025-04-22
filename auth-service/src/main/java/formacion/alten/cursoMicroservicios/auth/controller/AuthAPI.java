package formacion.alten.cursoMicroservicios.auth.controller;

import formacion.alten.cursoMicroservicios.auth.service.adapter.UserRequest;
import formacion.alten.cursoMicroservicios.auth.service.adapter.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Auth Endpoints", description = "Operations for managing authentication")
@RequestMapping("/api/v1/auth")
public interface AuthAPI {

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticates a user with username and password.")
    @ApiResponse(responseCode = "200", description = "Login successful", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponse.class)))
    @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content)
    ResponseEntity<String> login(@RequestBody UserRequest user) throws Exception;

    @PostMapping("/register")
    @Operation(summary = "User registration", description = "Registers a new user with username, password, and email.")
    @ApiResponse(responseCode = "201", description = "Registration successful", content = @Content)
    @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    ResponseEntity<UserResponse> register(@RequestBody UserRequest user);

}
