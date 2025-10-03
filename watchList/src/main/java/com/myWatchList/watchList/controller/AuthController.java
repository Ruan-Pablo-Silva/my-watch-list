package com.myWatchList.watchList.controller;
import com.myWatchList.watchList.service.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myWatchList.watchList.dto.LoginRequest;
import com.myWatchList.watchList.dto.LoginResponse;
import com.myWatchList.watchList.service.JwtService;

@RestController
@RequestMapping("api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthController(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }
    
    @PostMapping("/login") //TODO move it to a service and see what's necessary to return jwt, just made here to test faster
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return userRepository.findByEmail(loginRequest.getEmail())
            .filter(user -> user.getPassword().equals(loginRequest.getPassword()))
            .map(user -> {
                String token = jwtService.generateToken(user.getUserName());
                return ResponseEntity.ok(new LoginResponse(token));
            })
            .orElse(ResponseEntity.status(401).build());
    }
}
