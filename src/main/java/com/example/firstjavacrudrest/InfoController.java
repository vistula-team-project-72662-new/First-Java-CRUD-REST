package com.example.firstjavacrudrest;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class InfoController {

    @GetMapping("/api/info")
    @Operation(summary = "Get application information")
    public Map<String, Object> getInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("studentId", 72662);
        info.put("applicationName", "First Java CRUD REST");
        info.put("version", "1.0.0");
        return info;
    }
}
