package br.com.emprestimos.equipamentos.web;

import br.com.emprestimos.equipamentos.domain.*;
import jakarta.validation.constraints.*;
import java.time.Instant;

public final class ApiDtos {
    private ApiDtos() {}
    public record LoginRequest(@Email @NotBlank String email,@NotBlank String password) {}
    public record LoginResponse(String token,String type,long expiresInSeconds) {}
    public record UserRequest(@NotBlank String name,@Email @NotBlank String email,@NotBlank @Size(min=6) String password,Role role) {}
    public record UserResponse(Long id,String name,String email,Role role) { public static UserResponse of(User u){return new UserResponse(u.getId(),u.getName(),u.getEmail(),u.getRole());} }
    public record EquipmentRequest(@NotBlank String name,@NotBlank String patrimony) {}
    public record EquipmentResponse(Long id,String name,String patrimony,EquipmentStatus status) { public static EquipmentResponse of(Equipment e){return new EquipmentResponse(e.getId(),e.getName(),e.getPatrimony(),e.getStatus());} }
    public record LoanResponse(Long id,Long equipmentId,String equipmentName,String patrimony,String employeeEmail,Instant loanedAt,Instant dueAt,Instant returnedAt,LoanStatus status) {
        public static LoanResponse of(Loan l){return new LoanResponse(l.getId(),l.getEquipment().getId(),l.getEquipment().getName(),l.getEquipment().getPatrimony(),l.getEmployee().getEmail(),l.getLoanedAt(),l.getDueAt(),l.getReturnedAt(),l.getStatus());}
    }
    public record ErrorResponse(Instant timestamp,int status,String error,String message,String path) {}
}
