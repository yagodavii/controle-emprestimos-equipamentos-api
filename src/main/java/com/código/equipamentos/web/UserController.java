package br.com.emprestimos.equipamentos.web;
import br.com.emprestimos.equipamentos.service.UserService;
import br.com.emprestimos.equipamentos.web.ApiDtos.*;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/users") public class UserController {private final UserService service;public UserController(UserService service){this.service=service;}@PostMapping public UserResponse create(@Valid @RequestBody UserRequest r){return UserResponse.of(service.createEmployee(r));}@GetMapping @PreAuthorize("hasRole('ADMIN')") public List<UserResponse> all(){return service.findAll().stream().map(UserResponse::of).toList();}}
