package com.eckofox;

import com.eckofox.user.UserPasswordDTO;
import io.swagger.v3.core.util.Json;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @PostMapping("/test-body")
    public String testBody(@RequestBody UserPasswordDTO dto) {
        System.out.println(Json.pretty(dto));
        return "Received";
    }
}

