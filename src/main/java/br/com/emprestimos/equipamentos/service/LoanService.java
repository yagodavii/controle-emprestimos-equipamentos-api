package br.com.emprestimos.equipamentos.service;

import br.com.emprestimos.equipamentos.domain.*;
import br.com.emprestimos.equipamentos.exception.ApiExceptions;
import br.com.emprestimos.equipamentos.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*; import java.util.*;

@Service public class LoanService {
    private static final long TERM_DAYS=14;
    private final LoanRepository loans; private final UserRepository users; private final EquipmentRepository equipments;
    public LoanService(LoanRepository l,UserRepository u,EquipmentRepository e){loans=l;users=u;equipments=e;}
    @Transactional public Loan create(Long equipmentId,String email){
        User employee=users.findByEmailIgnoreCase(email).orElseThrow(()->new ApiExceptions.NotFound("Usuário não encontrado"));
        if(loans.hasOverdueLoan(email,Instant.now()))throw new ApiExceptions.Conflict("Colaborador possui empréstimo em atraso");
        Equipment equipment=equipments.findById(equipmentId).orElseThrow(()->new ApiExceptions.NotFound("Equipamento não encontrado"));
        if(equipment.getStatus()!=EquipmentStatus.AVAILABLE)throw new ApiExceptions.Conflict("Equipamento indisponível");
        Instant now=Instant.now(); equipment.loan(); return loans.save(new Loan(employee,equipment,now,now.plus(TERM_DAYS,java.time.temporal.ChronoUnit.DAYS)));
    }
    public List<Loan> mine(String email){return loans.findByEmployeeEmailIgnoreCaseOrderByLoanedAtDesc(email);}
    @Transactional public Loan returnLoan(Long id,String email){Loan loan=loans.findById(id).orElseThrow(()->new ApiExceptions.NotFound("Empréstimo não encontrado"));if(!loan.getEmployee().getEmail().equalsIgnoreCase(email))throw new ApiExceptions.Forbidden("Empréstimo pertence a outro colaborador");if(loan.getStatus()==LoanStatus.RETURNED)throw new ApiExceptions.Conflict("Empréstimo já devolvido");loan.returnLoan(Instant.now());loan.getEquipment().makeAvailable();return loan;}
}
