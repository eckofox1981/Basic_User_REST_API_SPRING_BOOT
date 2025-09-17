package com.eckofox.user;

import io.swagger.v3.core.util.Json;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.security.auth.login.LoginException;

@RestController
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequestMapping
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-user")
    public ResponseEntity<?> register(@RequestBody UserPasswordDTO dto) {
        System.out.println("create-user: " + Json.pretty(dto));
        try {
            return ResponseEntity.ok(userService.createUser(dto));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(500).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserPasswordDTO dto) {
        try {
            return ResponseEntity.status(202).body(userService.login(dto));
        } catch (IllegalAccessException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        } catch (LoginException e) {
            return ResponseEntity.status(406).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
