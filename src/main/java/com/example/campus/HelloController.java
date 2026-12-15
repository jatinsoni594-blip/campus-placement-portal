

package com.example.campus;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // @GetMapping("/")
    // public String home() {
    //     return "Welcome to Campus Placement Portal!";
    // }

    @GetMapping("/api/health")
    public String health() {
        return "Campus Placement Portal API is running!";
    }
}
