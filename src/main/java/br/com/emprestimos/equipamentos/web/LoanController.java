package br.com.emprestimos.equipamentos.web;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import br.com.emprestimos.equipamentos.service.LoanService;
import br.com.emprestimos.equipamentos.web.ApiDtos.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/loans") @SecurityRequirement(name="bearerAuth") public class LoanController {private final LoanService service;public LoanController(LoanService service){this.service=service;}@PostMapping("/{equipmentId}") @ResponseStatus(HttpStatus.CREATED) public LoanResponse create(@PathVariable Long equipmentId,Authentication auth){return LoanResponse.of(service.create(equipmentId,auth.getName()));}@GetMapping("/me") public List<LoanResponse> mine(Authentication auth){return service.mine(auth.getName()).stream().map(LoanResponse::of).toList();}@PatchMapping("/{id}/return") public LoanResponse returnLoan(@PathVariable Long id,Authentication auth){return LoanResponse.of(service.returnLoan(id,auth.getName()));}}
