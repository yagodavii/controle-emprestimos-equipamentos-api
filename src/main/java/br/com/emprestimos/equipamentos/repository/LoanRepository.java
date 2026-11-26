package br.com.emprestimos.equipamentos.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import br.com.emprestimos.equipamentos.domain.*;
import org.springframework.data.jpa.repository.*;
import java.time.Instant;
import java.util.*;
public interface LoanRepository extends JpaRepository<Loan,Long>{
    @EntityGraph(attributePaths={"employee","equipment"})
    List<Loan> findByEmployeeEmailIgnoreCaseOrderByLoanedAtDesc(String email);
    @Query("select count(l)>0 from Loan l where lower(l.employee.email)=lower(:email) and l.status='ACTIVE' and l.dueAt < :now") boolean hasOverdueLoan(String email,Instant now);
}
