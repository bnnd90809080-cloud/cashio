package com.cashio.admin;

import com.cashio.user.AppUser;
import com.cashio.user.AppUserRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AppUserRepository users;

    public AdminController(AppUserRepository users) {
        this.users = users;
    }

    @GetMapping("/users")
    public List<Map<String, Object>> listUsers() {
        return users.findAll().stream()
            .map(u -> Map.<String, Object>of(
                "id", u.getId(),
                "name", u.getName(),
                "email", u.getEmail(),
                "role", u.getRole(),
                "status", u.getStatus()
            ))
            .toList();
    }

    @PostMapping("/users/{id}/disable")
    public Map<String, String> disable(@PathVariable Long id) {
        AppUser user = users.findById(id).orElseThrow();
        user.setStatus("DISABLED");
        users.save(user);
        return Map.of("status", "DISABLED");
    }

    @PostMapping("/users/{id}/enable")
    public Map<String, String> enable(@PathVariable Long id) {
        AppUser user = users.findById(id).orElseThrow();
        user.setStatus("ACTIVE");
        users.save(user);
        return Map.of("status", "ACTIVE");
    }
}