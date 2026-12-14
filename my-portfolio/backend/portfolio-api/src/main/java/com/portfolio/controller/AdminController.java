package com.portfolio.controller;

import com.portfolio.dto.*;
import com.portfolio.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
public class AdminController {
    @GetMapping("/api/admin/me") public Map<String, String> me(Principal p) { return Map.of("username", p.getName()); }
}
