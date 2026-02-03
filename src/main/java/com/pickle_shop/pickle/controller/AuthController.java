package com.pickle_shop.pickle.controller;

import com.pickle_shop.pickle.dto.LoginRequest;
import com.pickle_shop.pickle.dto.RegisterRequest;
import com.pickle_shop.pickle.model.User;
import com.pickle_shop.pickle.repo.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
    @RequestMapping("/api/auth")
    @CrossOrigin(origins = "http://localhost:3000")
    public class AuthController {

        private final UserRepository userRepo;

        public AuthController(UserRepository userRepo) {
            this.userRepo = userRepo;
        }

        @PostMapping("/login")
        public ResponseEntity<?> login(@RequestBody LoginRequest req) {

            Optional<User> userOpt = userRepo.findByEmail(req.getEmail());

            // EMAIL NOT REGISTERED
            if (userOpt.isEmpty()) {
                return ResponseEntity
                        .badRequest()
                        .body("USER_NOT_REGISTERED");
            }

            User user = userOpt.get();

            // PASSWORD CHECK (plain for now)
            if (!user.getPassword().equals(req.getPassword())) {
                return ResponseEntity
                        .badRequest()
                        .body("INVALID_PASSWORD");
            }

            return ResponseEntity.ok(user);
        }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
            if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            return ResponseEntity
                    .badRequest()
                    .body("EMAIL_ALREADY_REGISTERED");
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(req.getPassword());

        userRepo.save(user);

        return ResponseEntity.ok("REGISTER_SUCCESS");
    }

}



