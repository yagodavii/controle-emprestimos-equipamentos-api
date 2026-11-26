package br.com.emprestimos.equipamentos.web;
import br.com.emprestimos.equipamentos.security.AuthService;
import br.com.emprestimos.equipamentos.web.ApiDtos.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") public class AuthController { private final AuthService auth; public AuthController(AuthService auth){this.auth=auth;} @PostMapping("/login") public LoginResponse login(@Valid @RequestBody LoginRequest request){return auth.login(request);} }
