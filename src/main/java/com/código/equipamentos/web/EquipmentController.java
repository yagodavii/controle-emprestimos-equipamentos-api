package br.com.emprestimos.equipamentos.web;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import br.com.emprestimos.equipamentos.service.EquipmentService;
import br.com.emprestimos.equipamentos.web.ApiDtos.*;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/equipments") @SecurityRequirement(name="bearerAuth") public class EquipmentController {private final EquipmentService service;public EquipmentController(EquipmentService service){this.service=service;}@GetMapping public List<EquipmentResponse> all(){return service.findAll().stream().map(EquipmentResponse::of).toList();}@PostMapping @PreAuthorize("hasRole('ADMIN')") public EquipmentResponse create(@Valid @RequestBody EquipmentRequest r){return EquipmentResponse.of(service.create(r));}@DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public void delete(@PathVariable Long id){service.delete(id);}}
