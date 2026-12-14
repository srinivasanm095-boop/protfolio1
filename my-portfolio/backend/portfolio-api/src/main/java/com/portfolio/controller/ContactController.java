package com.portfolio.controller;

import com.portfolio.dto.*;
import com.portfolio.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/api/contact")
public class ContactController {
    private final ContactService service;
    public ContactController(ContactService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> send(@Valid @RequestBody ContactDto dto) {
        service.create(dto);
        return Map.of("message", "Thanks! Your message has been sent.");
    }
    @GetMapping public List<ContactDto> all() { return service.all(); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { service.delete(id); }
}
