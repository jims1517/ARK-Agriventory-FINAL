package com.ark.agriventory.controllers;

import com.nav.agriventory.dto.user.UserCreateDTO;
import com.nav.agriventory.dto.user.UserDTO;
import com.nav.agriventory.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @GetMapping
    public List<UserDTO> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Integer id) { return service.findById(id); }

    @PostMapping
    public UserDTO create(@RequestBody UserCreateDTO dto) { return service.create(dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) { service.delete(id); }
}
